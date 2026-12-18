package com.utility.multithread;

public class RaceCondition {
    static long count;

    //incrementing the variable
    static void increment() {
        count++;
    }

    void main() throws InterruptedException {
        //runnable interface defines task for threads
        Runnable task = () -> {
            for (int i = 1; i <= 1000000; i++) {
                increment();
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join(); // main stops until t1 is done
        t2.join(); // main stops until t2 is done

        IO.println("Count = "+count); //main thread's output
        IO.println("Actual Expected count = 2000000");
    }


}

