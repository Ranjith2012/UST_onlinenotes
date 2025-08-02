package com.learningpath4_DataStructures;

import java.util.HashMap;
import java.util.Map;

public class DSA_HAshmap_Ass1 {
    public static void main(String[] args) {
        Map<Integer, String> m = new HashMap<>();

        m.put(1,"hi");
        m.put(2,"hiii");
        m.put(3,"hiiiiii");
        m.put(4,"hiiiiiiiii");

        System.out.println(m.containsValue("hi"));

        System.out.println(m.containsKey(3));
        System.out.println(m.get(4));

    }
}
