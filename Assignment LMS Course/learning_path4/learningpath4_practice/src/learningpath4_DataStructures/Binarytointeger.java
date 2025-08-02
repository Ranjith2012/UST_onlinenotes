package com.learningpath4_DataStructures;

public class Binarytointeger {
    public static void main(String[] args) {
        String s = "10110";
        int mul =1;
        int res=0;
        int len = s.length();

        for(int i=len-1;i>=0;i--){
            if(s.charAt(i)=='1'){
                res+=mul;
            }
            mul*=2;
        }
        System.out.println(res);
    }
}
