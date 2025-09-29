package dev.ning.thread;

public class ThreadDemo {

    public static void threadTest() {
        CustomThread customThread = new CustomThread();
        customThread.start();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        customThread.interrupt();

        try {
            customThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Thread implementRunnable =  new Thread(new ImplementRunnable());
        implementRunnable.start();



        Thread nonDaemon = new Thread(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Non-daemon finished");
            } catch (InterruptedException e) {}
        });
        nonDaemon.setDaemon(true); // default is non-daemon
        nonDaemon.start();
    }
}
