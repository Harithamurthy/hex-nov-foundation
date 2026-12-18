package com.utility.multithread;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadsWithExecutor {
    String[] emails={"sam@gmail.com","pradeep@gmail.com","khalid@gmail.com","akshara@gmail.com"};

    void main() throws InterruptedException{
        //we can use only 2 threads and reuse it bu using executorservice
        ExecutorService executor= Executors.newFixedThreadPool(2);
        for(String email:emails){
           executor.submit(()->{
               try{
                   sendEmail(email);
               }catch(InterruptedException e){
                   throw new RuntimeException(e);
               }
           });
            }
            executor.shutdown();
    }
    static void sendEmail(String email) throws InterruptedException{
        if(email.equals("pradeep@gmail.com"))
            Thread.sleep(2000);
        IO.println(Thread.currentThread().getName()+" thread sent email to "+email);
    }
}
