package com.utility.multithread;

public class WithThread {
    void main()throws InterruptedException {
        long startTime = System.currentTimeMillis();

        //creating 2 threads
        Thread t1 = new Thread(() -> {
            try {
                uploadVideo("Java");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread t2 = new Thread(() -> {
            try {
                uploadVideo("SQL");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        //starting threads
        t1.start();
        t2.start();

        t1.join();// main will wait for further execution until t1 is done
        t2.join();// main will wait for further execution until t2 is done

        IO.println("All uploads took"+(System.currentTimeMillis()-startTime)+" ms");

    }
    static void uploadVideo(String course)throws InterruptedException{
          for(int i=1;i<=3;i++){
              IO.println("Thread "+Thread.currentThread().getName()+" is uploading "+course+" video "+i);
              Thread.sleep(1000);
          }
    }
}
