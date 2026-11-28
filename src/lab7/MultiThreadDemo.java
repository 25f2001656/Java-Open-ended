package lab7;

import common.LabOutput;
import java.util.Random;

/**
 * Lab 7: Three-thread application.
 * Thread 1 generates a random integer every 1 second.
 * Thread 2 computes and prints the square if the integer is even.
 * Thread 3 computes and prints the cube if the integer is odd.
 */
public class MultiThreadDemo {
    private static class SharedNumber {
        int value;
        boolean hasValue = false;
        boolean done = false;
    }

    public static void run(LabOutput out) {
        out.println("=== Lab 7: Multi-Threaded Random / Square / Cube (6 cycles) ===");
        final SharedNumber shared = new SharedNumber();
        final int totalNumbers = 6;

        Thread generatorThread = new Thread(() -> {
            Random rand = new Random();
            try {
                for (int i = 1; i <= totalNumbers; i++) {
                    if (Thread.currentThread().isInterrupted()) break;
                    int num = rand.nextInt(50) + 1;
                    synchronized (shared) {
                        while (shared.hasValue && !shared.done) {
                            shared.wait();
                        }
                        shared.value = num;
                        shared.hasValue = true;
                        out.println("[Thread-1 Generator] Generated #" + i + ": " + num);
                        shared.notifyAll();
                    }
                    Thread.sleep(1000);
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            } finally {
                synchronized (shared) {
                    shared.done = true;
                    shared.notifyAll();
                }
            }
        }, "GeneratorThread");

        Thread squareThread = new Thread(() -> {
            try {
                while (true) {
                    int n;
                    synchronized (shared) {
                        while (!shared.hasValue && !shared.done) {
                            shared.wait();
                        }
                        if (shared.done && !shared.hasValue) break;
                        if (shared.value % 2 != 0) {
                            shared.wait();
                            continue;
                        }
                        n = shared.value;
                        shared.hasValue = false;
                        shared.notifyAll();
                    }
                    out.println("  -> [Thread-2 Square] " + n + " is EVEN -> Square = " + (n * n));
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }, "SquareThread");

        Thread cubeThread = new Thread(() -> {
            try {
                while (true) {
                    int n;
                    synchronized (shared) {
                        while (!shared.hasValue && !shared.done) {
                            shared.wait();
                        }
                        if (shared.done && !shared.hasValue) break;
                        if (shared.value % 2 == 0) {
                            shared.wait();
                            continue;
                        }
                        n = shared.value;
                        shared.hasValue = false;
                        shared.notifyAll();
                    }
                    out.println("  -> [Thread-3 Cube]   " + n + " is ODD  -> Cube   = " + (n * n * n));
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }, "CubeThread");

        squareThread.start();
        cubeThread.start();
        generatorThread.start();

        try {
            generatorThread.join();
            squareThread.join();
            cubeThread.join();
        } catch (InterruptedException ex) {
            generatorThread.interrupt();
            squareThread.interrupt();
            cubeThread.interrupt();
            Thread.currentThread().interrupt();
            out.println("[Stopped by user]");
        }
        out.println("Multi-thread execution finished.\n");
    }
}
