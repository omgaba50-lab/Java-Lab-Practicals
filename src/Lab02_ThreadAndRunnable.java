class TaskUsingThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " is running: " + i);
        }
    }
}

class TaskUsingRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running: " + i);
        }
    }
}

public class Lab02_ThreadAndRunnable {
    public static void main(String[] args) {
        TaskUsingThread first = new TaskUsingThread();
        first.setName("Thread class task");

        Thread second = new Thread(new TaskUsingRunnable(), "Runnable task");

        first.start();
        second.start();
    }
}
