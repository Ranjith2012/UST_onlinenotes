package com.learningpath4_DataStructures;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class DSA_ASS1 {
    public static void main(String[] args) {
        String t ="Uncle";
        try {
            FileReader f = new FileReader("C://Users//new//Desktop//UST//Assignment LMS Course//course_practice//mynewfile.txt");
            Scanner  sc = new Scanner(f);
            while(sc.hasNext()){
                String word = sc.next();
                if(word.equals(t)){
                    System.out.println("Element Found :"+word);
                    break;
                }
                else{
                    System.out.println("Not Found");
                    break;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
