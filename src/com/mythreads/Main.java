/**
 * Java program to create, start, and join threads.
 */

package com.mythreads;

/**
 * Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating thread.
        Thread t1 = new MyThread();
        // Giving thread a name.
        t1.setName("FirstThread");
        // Setting a priority.
        t1.setPriority(10); // Maximal priority.

        // Creating thread.
        Thread t2 = new MyThread();
        // Giving thread a name.
        t2.setName("SecondThread");
        // Setting a priority.
        t2.setPriority(5);


        try {
            // Starting threads.
            t1.start();
            // Giving t1 to execute first.
            t1.join();
            // t2 completes execution after t1 finishes.
            t2.start();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

// MyThread class.
class MyThread extends Thread {

    public void run() {
        try {
            for(int i = 0; i < 5; i++) {

                System.out.println("For iteration i = " + i + " thread with name: " + Thread.currentThread().getName());

                if ("SecondThread".equals(Thread.currentThread().getName())) {

                    // Letting another threads with the same or higher priority to execute.
                    Thread.currentThread().yield();

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
