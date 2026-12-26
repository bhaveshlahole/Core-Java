package com.collections.set.treeset;
import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo1 {
    public static void main(String[] args) {
        // TreeSet
        TreeSet<Object> ts1 = new TreeSet<>();
        ts1.add(9);
        ts1.add(1);
        ts1.add(5);
        ts1.add(4);
        ts1.add(2);
        ts1.add(2);

        //Printing TreeSet Objects

        System.out.println(ts1);

        // Printing in Descending Order

        Iterator<Object> descIter = ts1.descendingIterator();
        descIter.forEachRemaining(System.out :: println);

    }
}
