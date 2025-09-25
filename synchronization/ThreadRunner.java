

public class ThreadRunner {
    public static void main(String[] args) {
        for(int i = 0; i < 5; i++) {
            Thread t1 = new Thread(() -> {
                System.out.println("Thread is running with Lambda 1");
            });
            Thread t2 = new Thread(() -> System.out.println("Thread is running with Lambda 2"));
            t1.start();
            t2.start();
        }
    }    
}
