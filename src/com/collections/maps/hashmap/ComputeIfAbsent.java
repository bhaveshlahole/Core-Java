package com.collections.maps.hashmap;

import java.util.HashMap;

public class ComputeIfAbsent {
    public static void main(String[] args) {
        HashMap<String ,Integer> map = new HashMap<>();
        map.computeIfAbsent("Apple", (key)-> key.length()+1);
        map.computeIfAbsent("Apple",key -> 20);
        map.computeIfAbsent("Mango",key -> 50);
        map.computeIfAbsent("Grapes",key -> 100);
        map.computeIfAbsent(null,key -> 90);
        map.computeIfAbsent("Kiwi", key -> null);System.out.println(map);
    }
}
