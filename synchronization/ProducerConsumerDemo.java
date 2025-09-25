class ProducerConsumer {
    private final int capacity;
    private final java.util.Queue<Integer> queue = new java.util.LinkedList<>();
    private int value = 0;

    public ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    // Producer task
    class Producer implements Runnable {
        @Override
        public void run() {
            synchronized (queue) {
                while (queue.size() == capacity) {
                    try {
                        System.out.println("Queue is full, producer is waiting...");
                        queue.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                queue.add(value++);
                System.out.println("Produced: " + (value - 1));
                queue.notifyAll();
            }
        }
    }

    // Consumer task
    class Consumer implements Runnable {
        @Override
        public void run() {
            synchronized (queue) {
                while (queue.isEmpty()) {
                    try {
                        System.out.println("Queue is empty, consumer is waiting...");
                        queue.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                int val = queue.poll();
                System.out.println("Consumed: " + val);
                queue.notifyAll();
            }
        }
    }
}


public class ProducerConsumerDemo {
    public static void main(String[] args) {
        ProducerConsumer pc = new ProducerConsumer(5);

        while (true) {
            Thread producer = new Thread(pc.new Producer());
            Thread consumer = new Thread(pc.new Consumer());
            producer.start();
            consumer.start();
        }
    }
}
