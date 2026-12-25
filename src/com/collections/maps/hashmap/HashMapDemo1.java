package com.collections.maps.hashmap;
import java.util.*;

public class HashMapDemo1 {
    public static void main(String[] args) {
        // Creating the HashMap through default capacity
        HashMap<Integer,String> maps = new HashMap<>();
        // using put() method to insert the key and value pair
        maps.put(1,"Vanilla");
        maps.put(2,"ButterScotch");
        maps.put(3,"Chocolate");
        maps.put(4,"Cotton Candy");
        //Printing the Maps key and value
        System.out.println("Map Entries "+ maps);

        // Printing key of map interface through for each loop using keySet() method

        System.out.println("---------- Printing Keys -------------");

        for(Integer key : maps.keySet())
        {
            System.out.println("Key is : "+key);
        }
        System.out.println("---------- Printing Values -------------");

        // Printing the values of Map interface through values() method
        for(String val : maps.values())
        {
            System.out.println("Value is : "+val);
        }

    }
}
