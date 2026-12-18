package com.utility.multithread;

public class SynchronizedDemo {
    static long count;
    //synchronized allows t1 to wait until it finishes and allows t2 to access
    synchronized static void increment(){
        count++;
    }
    void main()throws InterruptedException{
        Runnable task=()->{
            for(int i=1;i<=1000000;i++){
                increment();
            }
        };
        Thread t1=new Thread(task);
        Thread t2=new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        IO.println("Count = "+count);
        IO.println("Actuual count = 2000000");
    }
}
