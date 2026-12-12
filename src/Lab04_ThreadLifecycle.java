public class Lab04_ThreadLifecycle {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker thread is running.");
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Worker interrupted.");
            }
        });

        System.out.println("State before start: " + worker.getState());
        worker.start();

        Thread.sleep(200);
        System.out.println("State while sleeping: " + worker.getState());

        worker.join();
        System.out.println("State after completion: " + worker.getState());

        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread is working.");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        daemon.setDaemon(true);
        daemon.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Is daemon: " + daemon.isDaemon());
        System.out.println("Thread priority: " + daemon.getPriority());
        daemon.start();
    }
}
