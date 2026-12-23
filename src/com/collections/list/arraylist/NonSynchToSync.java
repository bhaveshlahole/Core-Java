package com.collections.list.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class NonSynchToSync {

    public static void main(String[] args) {
        // Creating The Array List
        ArrayList<String> al = new ArrayList<>();
        al.add("Hyderabad");
        al.add("Bengaluru");
        al.add("Mumbai");
        al.add("Pune");

        System.out.print(al);

        // Conversion of Non Synchronized Collection To Synchronized Collection
        System.out.println("\nSynchronized Collection ");
        List<String> synclist = Collections.synchronizedList(al);
        synclist.forEach(System.out::println);

        // ListIterator Declaration

        ListIterator<String> ltrtr = synclist.listIterator();

        System.out.println("Printing In Forward Direction");
        while (ltrtr.hasNext()) {
            System.out.println(ltrtr.next());
        }
        System.out.println("Printing in Backward Direction ");
        while (ltrtr.hasPrevious()) {
            System.out.println(ltrtr.previous());
        }
    }
}
