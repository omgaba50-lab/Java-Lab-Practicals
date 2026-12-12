public class Lab03_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        Thread first = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("First thread: " + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("First thread interrupted.");
            }
        });

        Thread second = new Thread(() -> {
            System.out.println("Second thread starts after first thread.");
        });

        Thread sleeping = new Thread(() -> {
            try {
                System.out.println("Sleeping thread started.");
                Thread.sleep(5000);
                System.out.println("Sleeping thread completed.");
            } catch (InterruptedException e) {
                System.out.println("Sleeping thread was interrupted.");
            }
        });

        first.start();
        sleeping.start();

        first.join();
        second.start();

        Thread.sleep(700);
        sleeping.interrupt();

        first.join();
        second.join();
        sleeping.join();

        System.out.println("Main thread completed.");
    }
}
