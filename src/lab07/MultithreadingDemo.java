package lab07;

class CalculationThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Calculation: " + (i * 10));
            try {
                // Thread.sleep() pauses the thread -> TIMED_WAITING state
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // Interrupt is the safe way to stop a thread (stop() is deprecated)
                System.out.println("Calculation thread stopped.");
                return;
            }
        }
    }
}

class LoggingThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Logging: Task " + i);
            try {
                // Thread.sleep() pauses the thread -> TIMED_WAITING state
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                // Interrupt is the safe way to stop a thread (stop() is deprecated)
                System.out.println("Logging thread stopped.");
                return;
            }
        }
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        // Threads are created here -> NEW state
        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        System.out.println("Starting threads...");
        // start() moves both threads to the RUNNABLE state
        t1.start();
        t2.start();

        // join() makes main wait until both threads are TERMINATED
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Both threads completed.");
    }
}
