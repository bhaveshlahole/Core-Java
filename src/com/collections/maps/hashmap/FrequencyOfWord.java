package com.collections.maps.hashmap;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfWord {
    public static void main(String[] args) {
        Map<String,Integer> hm = new HashMap<>();
        String text = "Java is fun, java is powerful java is great";

        String []words = text.split(" ");
        for(String word : words)
        {
            hm.put(word,hm.getOrDefault(word,0)+1);
        }
        System.out.println(hm);
    }
}
