package dev.ning.thread;

import java.util.concurrent.TimeUnit;

import static java.lang.Integer.MAX_VALUE;

public class CustomThread extends Thread {

    public void run() {

        System.out.println("CustomThread: " + Thread.currentThread().getName());
//        for (int i = 0; i < MAX_VALUE; i++) {
//            if(Thread.currentThread().isInterrupted()) break;
//            System.out.println("Downloading......" + i);
//        }
//        try {
//            TimeUnit.SECONDS.sleep(3);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
    }
}
