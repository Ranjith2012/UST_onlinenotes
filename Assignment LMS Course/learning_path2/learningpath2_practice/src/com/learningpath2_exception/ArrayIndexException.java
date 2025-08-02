package com.learningpath2_exception;


public class  ArrayIndexException  {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int i=10;
        try {
            int result = accessArrayElement(numbers, i);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e + "Exception Perfectly handled");
        }
    }

    private static int accessArrayElement(int[] array, int index) {
            if (index < 0 || index >= array.length) {
                throw new ArrayIndexOutOfBoundsException("Invalid array index");
            }
        return array[index];
    }
}