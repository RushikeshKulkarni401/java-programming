import java.util.concurrent.BlockingDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

class ProducerConsumer {
    private final BlockingDeque<Integer> queue;
    AtomicInteger value = new AtomicInteger(0);

    ProducerConsumer(int capacity) {
        this.queue = new LinkedBlockingDeque<>(capacity);
    }

    class Producer implements Runnable {
        @Override
        public void run() {
            while (true) {
                try {
                    queue.put(value.getAndIncrement());
                    System.out.println("Produced: " + (value.get() - 1));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    class Consumer implements Runnable {
        @Override
        public void run() {
            while (true) {
                try {
                    int val = queue.take();
                    System.out.println("Consumed: " + val);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
} 
public class ProducerConsumerBlockingQueue {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        ProducerConsumer pc = new ProducerConsumer(5);
    
        executor.execute(pc.new Producer());
        executor.execute(pc.new Consumer());
    }    
}
