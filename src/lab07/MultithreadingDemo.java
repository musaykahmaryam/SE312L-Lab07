package lab07;

class CalculationThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Calculation: " + (i * 10));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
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
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Logging thread stopped.");
                return;
            }
        }
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        System.out.println("Starting threads...");
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Both threads completed.");
    }
}
