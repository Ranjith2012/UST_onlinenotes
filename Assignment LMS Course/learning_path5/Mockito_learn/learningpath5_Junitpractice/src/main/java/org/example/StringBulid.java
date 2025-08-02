package org.example;

public class StringBulid {

    public  String build(String str){
        if(str.length()<=2) {
            return str.replaceAll("A","");
        }
        String n = str.substring(0,2);
        String begin=str.substring(2);
        return n.replaceAll("A","")+begin;
    }

    public boolean stringequals(String str){
        if(str.length()<=1){
            return false;
        }
        else{
            return true;
        }
    }
}
