package com.utility.multithread;
import java.util.HashMap;
import java.util.Map;

public class HashMapThread {
    static Map<Integer,String>map=new HashMap<>();//sometimes hashmap lost updates for large records
    void main() throws InterruptedException{

        Thread t1 = new Thread(()->{
            for(int i=1;i<=100000;i++){
                map.put(i, "Record " + i);
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=100001;i<=200000;i++){
                map.put(i, "Record " + i);
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        IO.println("Number of records in Map: " + map.size());
    }
}
