package com.learningpath2_exception;

public class Threadclass implements Runnable{
    public void run(){
        for(int i=0;i<5;i++) {
            try {
                System.out.println("New thread "+i);
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        Runnable r = new Threadclass();
        Thread obj = new Thread(r);
        obj.start();
    }
}
