package com.learningpath4_DataStructures;

import java.util.HashMap;
import java.util.Map;

public class Hashmaps {
    public static void main(String[] args) {
        Map<Integer,String> hash = new HashMap<>();

        hash.put(14,"rash");
        hash.put(15,"mani");
        hash.put(18,"kathi");
        hash.put(16,"goat");
        hash.put(19,"CWC");
        hash.put(13,"nil");

        System.out.println("Print Original "+hash);

        System.out.println(hash.get(18));

        System.out.println(hash.containsKey(20));

        System.out.println(hash.containsValue("nil"));

        System.out.println(hash.remove(16));
        System.out.println(hash.remove(13,"nil"));

        System.out.println(hash.replace(14,"ranjith"));
        System.out.println(hash.replace(19,"CWC","new"));


        System.out.println("Print Original "+hash);
    }
}
