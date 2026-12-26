package com.collections.set.linkedhashset;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo01 {
    public static void main(String[] args) {
        // Declaring the LinkedHashSet

        LinkedHashSet<Integer> linkhashset = new LinkedHashSet<>();
        linkhashset.add(10);
        linkhashset.add(20);
        linkhashset.add(5);
        linkhashset.add(7);
        System.out.println(linkhashset);

        // Checking the Element is present or not

        int elementToChek = 10;
        if(linkhashset.contains(elementToChek))
        {
            System.out.println("Element is : "+elementToChek+" : Element is Present in LinkedHashSet");
        }

        // Removing The Element from the LinkedHashSet
        int elementToRemove = 20;
        if(linkhashset.remove(elementToRemove))
        {
            System.out.println("Element to remove is : "+ elementToRemove+" And Element is Removed from linked hash Set");
        }
        else
        {
            System.out.println("Element is not present in linked hashset");
        }
    }
}
