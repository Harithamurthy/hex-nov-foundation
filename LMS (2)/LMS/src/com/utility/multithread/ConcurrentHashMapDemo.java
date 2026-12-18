package com.utility.multithread;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    static Map<Integer,String>map=new ConcurrentHashMap<>();//instead of  hashmap, for large record updates use concurrentHashMap
    void main()throws InterruptedException{
        Thread t1=new Thread(()->{
          for(int i=1;i<=100000;i++){
              map.put(i,"record"+i);
          }
        });
        Thread t2=new Thread(()->{
            for(int i=100000;i<=200000;i++){
                map.put(i,"record"+i);
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        IO.println("Number of records in Map: " + map.size());
    }
}