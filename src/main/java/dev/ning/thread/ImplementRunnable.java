package dev.ning.thread;

public class ImplementRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("ImplementRunnable: "+ Thread.currentThread().getName());
    }

}
