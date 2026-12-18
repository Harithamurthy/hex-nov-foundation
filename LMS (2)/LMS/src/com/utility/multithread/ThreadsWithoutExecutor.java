package com.utility.multithread;

public class ThreadsWithoutExecutor {
    String[] emails={"sam@gmail.com","pradeep@gmail.com","khalid@gmail.com","akshara@gmail.com"};
    void main() throws InterruptedException{
        for(String email:emails){
         Thread t=new Thread(()->{
             try{
                 sendEmail(email);
             } catch (InterruptedException e) {
                 throw new RuntimeException(e);
             }

        });
         t.start();
        }
    }
    static void sendEmail(String email)throws InterruptedException{
        if(email.equals("khalid@gmail.com"))
            Thread.sleep(1000);
        IO.println(Thread.currentThread().getName()+" thread sent email to "+email);
    }
}
