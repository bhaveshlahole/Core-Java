package com.collections.maps.treemap;

import java.util.TreeMap;

public class TreeMapDemo1 {
    public static void main(String[] args) {
        // Tree Map
        TreeMap<Object , String> t = new TreeMap<>();
        t.put(4,"Ravi");
        t.put(7,"Ashwin");
        t.put(2,"Ananya");
        t.put(1,"Dinesh");
        t.put(9,"Ravi");
        t.put(3,"Ankit");
        t.put(5,"null");


        // Printing Tree Map
        System.out.println(t);
    }
}
