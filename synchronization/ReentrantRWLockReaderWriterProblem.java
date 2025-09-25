import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class ReaderWriterProblem {

    ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock(true); // readers dont surpass writers
    int val = 0;

    class Reader implements Runnable {
        @Override
        public void run() {
            while (true) {
                try {
                    rwLock.readLock().lock();
                    System.out.println("Read value: " + val);
                } finally {
                    rwLock.readLock().unlock();
                }

                
                try { Thread.sleep(10000); } catch (InterruptedException e) { break; }
            }
        }
    }

    class Writer implements Runnable {
        @Override
        public void run() {
            while (true) {
                try {
                    rwLock.writeLock().lock();
                    System.out.println("write value: " + (++val));
                } finally {
                    rwLock.writeLock().unlock();
                }

                try { Thread.sleep(100); } catch (InterruptedException e) { break; }
            }
        }
    }
}

public class ReentrantRWLockReaderWriterProblem {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        ReaderWriterProblem rwProblem = new ReaderWriterProblem();
        for(int i = 0; i < 5; i++) executor.execute(rwProblem.new Reader());
        executor.execute(rwProblem.new Writer());
    }
}
