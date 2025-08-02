package com.learningpath2_exception;


class myexception extends Exception{
    void msg(){
        System.out.println("The Negative values are Not handled");
    }
}

public class Customexception {
    public static void main(String[] args) {
        int n =-5;

        try{
            find(n);
        }
        catch(myexception e){
            System.out.println(e+" The exception can be handled");
        }
    }
    public static int find(int n) throws myexception{
        if (n < 0) {
            throw new myexception();
        }
        return n;
    }
}
