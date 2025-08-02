package com.leanrningpath3;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task1 extends Thread{
    public void run(){
        for (int i=0;i<20;i++){
            if (i%2==0){
                System.out.println("Even number is "+i);
            }
        }
        try{
            Thread.sleep(4000);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

class Task2 extends Thread{
    public void run(){
        for (int i=0;i<20;i++){
            if (i%2!=0){
                System.out.println("Odd number is "+i);
            }
        }
    }
}

public class Executorserviceclass {
    public static void main(String[] args) {
        ExecutorService executeservice = Executors.newSingleThreadExecutor();
        executeservice.execute(new Task1());
        executeservice.execute(new Task2());
        executeservice.shutdown();
    }
}
