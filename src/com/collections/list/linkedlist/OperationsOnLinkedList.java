package com.collections.list.linkedlist;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class OperationsOnLinkedList {
    public static void main(String[] args) {

        // Store the element based on the index in a non-contiguous memory location
        LinkedList<Integer> list = new LinkedList<>();
        list.add(100);
        list.add(900);
        list.add(1200);
        list.add(1400);
        System.out.println("Element at position " + list.indexOf(900) + " : " + list.get(1));

        // Adding or deleting the element from first and last position

        LinkedList<String> listOfnames = new LinkedList<>();
        listOfnames.add("Scott");
        listOfnames.addFirst("Alen");
        listOfnames.addLast("John");

        System.out.println("Linked List Elements : " + listOfnames);

        // Removing the elements from the linkedlist

        listOfnames.removeFirst();
        listOfnames.removeLast();
        System.out.println("New Linked List Elements are : " + listOfnames);

        List<String> listOfName = Arrays.asList("Ravi", "Ankit", "Rahul");
        LinkedList<String> name = new LinkedList<>(listOfName);

        // Sorting in ascending order of name
        name.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("Printing in Ascending Order of name : ");
        name.forEach(System.out::println);

        // Sorting in descending order of name
        name.sort((s1, s2) -> s2.compareTo(s1));
        System.out.println("Printing in descending order of name : ");
        name.forEach(System.out::println);
    }

}
