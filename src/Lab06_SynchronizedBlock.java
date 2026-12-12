class SharedWork {
    void performTask(String taskName) {
        System.out.println(Thread.currentThread().getName() + " is preparing " + taskName);

        synchronized (this) {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " is performing " + taskName + " step " + i);
            }
        }

        System.out.println(Thread.currentThread().getName() + " completed " + taskName);
    }
}

public class Lab06_SynchronizedBlock {
    public static void main(String[] args) {
        SharedWork work = new SharedWork();

        Thread first = new Thread(() -> work.performTask("Report"), "Thread-1");
        Thread second = new Thread(() -> work.performTask("Invoice"), "Thread-2");

        first.start();
        second.start();
    }
}
