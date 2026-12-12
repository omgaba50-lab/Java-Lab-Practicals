class Counter {
    int count = 0;

    void increaseWithoutSync() {
        count++;
    }

    synchronized void increaseWithSync() {
        count++;
    }
}

public class Lab05_RaceConditionSynchronization {
    static void performTask(Counter counter, boolean useSync) throws InterruptedException {
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100000; j++) {
                    if (useSync) {
                        counter.increaseWithSync();
                    } else {
                        counter.increaseWithoutSync();
                    }
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Final count: " + counter.count);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Without synchronization:");
        performTask(new Counter(), false);

        System.out.println("\nWith synchronization:");
        performTask(new Counter(), true);

        System.out.println("Expected count: 500000");
    }
}
