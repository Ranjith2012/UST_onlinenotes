package com.learningpath4_DataStructures;

import java.io.*;
import java.util.Scanner;

public class Filereading {
    public static void filereader(){
        try{
            FileReader f = new FileReader("C://Users//new//Desktop//UST//Assignment LMS Course//learning_path2//Librarymanagementsystem_Assignement//book.txt");
            Scanner sc = new Scanner(f);
            while(sc.hasNext()){
                System.out.print(sc.next());
            }
        }catch (FileNotFoundException e){
            e.printStackTrace();
        }
    }


    public static void filewriter()  throws IOException {
        File f = new File("mynewfile.txt");
        FileWriter fw = new FileWriter(f);
        fw.write("Hi my Boomer Uncle");
        fw.close();

    }

    public static void main(String[] args) throws IOException {

        filereader();
        filewriter();

    }
}
