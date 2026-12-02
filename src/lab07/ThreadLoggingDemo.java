package lab07;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

class ThreadLogger {
    public synchronized void log(String message) {
        try (PrintWriter writer =
                new PrintWriter(new FileWriter("thread_log.txt", true))) {
            writer.println(LocalDateTime.now()
                    + " - " + Thread.currentThread().getName()
                    + " - " + message);
        } catch (IOException e) {
            System.out.println("Error writing log: " + e.getMessage());
        }
    }
}

public class ThreadLoggingDemo {
    public static void main(String[] args) {
        ThreadLogger logger = new ThreadLogger();

        Runnable task = () -> {
            logger.log("Thread started.");
            for (int i = 1; i <= 5; i++) {
                logger.log("Performing task " + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    logger.log("Thread interrupted.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            logger.log("Thread completed.");
        };

        Thread t1 = new Thread(task, "Worker 1");
        Thread t2 = new Thread(task, "Worker 2");
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Logging completed.");
        System.out.println("Check thread_log.txt in your project directory.");
    }
}
