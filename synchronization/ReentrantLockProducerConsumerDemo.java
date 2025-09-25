import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import java.util.Queue;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class ProducerConsumer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;
    private int value = 0;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    // Producer task
    class Producer implements Runnable {
        @Override
        public void run() {
            while (true) {
                lock.lock();  // acquire the lock
                try {
                    while (queue.size() == capacity) {
                        System.out.println("Queue is full, producer waiting...");
                        notFull.await(); // wait until space is available
                    }
                    queue.add(value++);
                    System.out.println("Produced: " + (value - 1));
                    notEmpty.signal(); // signal a waiting consumer
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } finally {
                    lock.unlock();
                }

                // optional sleep to slow down production
                try { Thread.sleep(100); } catch (InterruptedException e) { break; }
            }
        }
    }

    // Consumer task
    class Consumer implements Runnable {
        @Override
        public void run() {
            while (true) {
                lock.lock();
                try {
                    while (queue.isEmpty()) {
                        System.out.println("Queue is empty, consumer waiting...");
                        notEmpty.await(); // wait until an item is available
                    }
                    int val = queue.poll();
                    System.out.println("Consumed: " + val);
                    notFull.signal(); // signal a waiting producer
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } finally {
                    lock.unlock();
                }

                // optional sleep to slow down consumption
                try { Thread.sleep(150); } catch (InterruptedException e) { break; }
            }
        }
    }
}



public class ReentrantLockProducerConsumerDemo {
    public static void main(String[] args) {
        ProducerConsumer pc = new ProducerConsumer(5);
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Start 2 producers
        executor.execute(pc.new Producer());
        executor.execute(pc.new Producer());

        // Start 2 consumers
        executor.execute(pc.new Consumer());
        executor.execute(pc.new Consumer());
    }
}
