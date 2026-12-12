import java.util.LinkedList;
import java.util.Queue;

class Buffer {
    private Queue<Integer> items = new LinkedList<>();
    private final int capacity = 3;

    synchronized void produce(int value) throws InterruptedException {
        while (items.size() == capacity) {
            System.out.println("Buffer is full. Producer is waiting.");
            wait();
        }

        items.add(value);
        System.out.println("Produced: " + value + " | Buffer: " + items);
        notifyAll();
    }

    synchronized int consume() throws InterruptedException {
        while (items.isEmpty()) {
            System.out.println("Buffer is empty. Consumer is waiting.");
            wait();
        }

        int value = items.remove();
        System.out.println("Consumed: " + value + " | Buffer: " + items);
        notifyAll();
        return value;
    }
}

public class Lab07_ProducerConsumer {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 8; i++) {
                    buffer.produce(i);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 8; i++) {
                    buffer.consume();
                    Thread.sleep(600);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
