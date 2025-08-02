package com.learningpath4_DataStructures;

public class DSA_Ass2 {
    public static void main(String[] args) {
        String s="Hi my world";

        System.out.println(s.length());

        System.out.println(s.toLowerCase());

        System.out.println(s.toUpperCase());

        for(int i=0;i<s.length();i++) {
            System.out.print(s.charAt(i));
        }
        System.out.println();
        System.out.println(s.substring(2,6));
    }
}
