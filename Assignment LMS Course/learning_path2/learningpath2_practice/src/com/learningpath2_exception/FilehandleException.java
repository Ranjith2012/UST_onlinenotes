package com.learningpath2_exception;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FilehandleException {
    private static void readfile(String fileName) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
    public static void main(String[] args) {
        String file = "Sample.txt";
        try{
            readfile(file);
        }
        catch (IOException e){
            System.out.println(e);
            System.out.println("This file not Occured");
        }
    }
}


