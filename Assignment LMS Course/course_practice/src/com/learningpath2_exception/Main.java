package com.learningpath2_exception;

public class Main {
    public static void main(String[] args) throws Exception{
        int numerator = 10;
        int denominator = 0;

        int result = divideNumbers(numerator, denominator);
        System.out.println("Result: " + result);
    }

    private static int divideNumbers(int numerator, int denominator) {
        try{
            return numerator / denominator;
        }
        catch(ArithmeticException e){
            e.printStackTrace();
            return 0;
        }
    }
}