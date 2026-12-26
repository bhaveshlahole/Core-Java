package com.collections.maps.linkedhashmap;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo1 {
    public static void main(String[] args) {
        // Declaration of the HashMap
        LinkedHashMap<Integer,String> lhm1 = new LinkedHashMap<>();
        lhm1.put(1,"Ravi");
        lhm1.put(1,"Raj");
        lhm1.putIfAbsent(1,"Ravi");
        lhm1.put(5,"Scott");
        lhm1.put(4,null);
        lhm1.put(2,"Smith");
        lhm1.put(null,"John");
        lhm1.put(null,"Alen");

        // Printing the HashMap

        lhm1.forEach((k,v)-> System.out.println(k + " : "+v));
    }
}
