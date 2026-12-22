package com.collections.list.arraylist;

import java.util.*;
// Program on the arraylist and vector
public class Arraylist1 {
    public static void main(String[] args) {
        // Declaring The Arraylist

        ArrayList<String> list  = new ArrayList<>();
        list.add("Virat");
        list.add("Rahul");
        list.add("Rohit");

        System.out.println(list);
        // Declaring the Vector
        Vector <String> v1 = new Vector<>();
        v1.add("Shami");
        v1.add("Bumraha");
        v1.add("Siraj");

        System.out.println(v1);
        // Adding the arraylist and vector by addAll() method
        list.addAll(v1);
        list.forEach(System.out :: println);

        System.out.println("Retain All");

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Rohit");
        list1.add("Virat");
        list1.add("Hardik");

        Vector<String> list2 = new Vector<>();
        list2.add("Abhishek");
        list2.add("Head");
        list2.add("Hardik");
        // Retaining all elements common elements from arraylist and vector
        list1.retainAll(list2);
        list1.forEach(System.out :: println);
    }
}
