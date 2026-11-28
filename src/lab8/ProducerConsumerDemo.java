package lab8;

import common.LabOutput;

/**
 * Lab 8: Producer-Consumer problem using inter-thread communication (wait / notifyAll).
 */
public class ProducerConsumerDemo {
    private static class SharedBuffer {
        private int item;
        private boolean available = false;

        public synchronized void produce(int value, LabOutput out) throws InterruptedException {
            while (available) {
                wait();
            }
            item = value;
            available = true;
            out.println("[Producer] Produced item: " + item);
            notifyAll();
        }

        public synchronized int consume(LabOutput out) throws InterruptedException {
            while (!available) {
                wait();
            }
            int consumed = item;
            available = false;
            out.println("[Consumer] Consumed item: " + consumed);
            notifyAll();
            return consumed;
        }
    }

    public static void run(LabOutput out) {
        out.println("=== Lab 8: Producer-Consumer (Inter-Thread Communication) ===");
        final SharedBuffer buffer = new SharedBuffer();
        final int itemCount = 6;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= itemCount; i++) {
                    buffer.produce(i * 10, out);
                    Thread.sleep(300);
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }, "ProducerThread");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= itemCount; i++) {
                    buffer.consume(out);
                    Thread.sleep(450);
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }, "ConsumerThread");

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException ex) {
            producer.interrupt();
            consumer.interrupt();
            Thread.currentThread().interrupt();
            out.println("[Stopped by user]");
        }
        out.println("Producer-Consumer execution finished.\n");
    }
}
