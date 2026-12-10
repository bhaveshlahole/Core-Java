package com.collections.vector;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class PossibleWaysToRetriveData {
    public static void main(String[] args) {
        Vector<String> listOfCity = new Vector<String>();
        listOfCity.add("Mumbai");
        listOfCity.add("Pune");
        listOfCity.add("Vizag");
        listOfCity.add("Hyderabad");

        System.out.println("\nRetrieving through toString() Method : ");
        System.out.println(listOfCity.toString());
        System.out.println();
        System.out.println("retrieving through Ordinary For loop");



        for(int i = 0; i<listOfCity.size(); i++)

        {
            System.out.println(listOfCity.get(i));
        }

        System.out.println("\nRetrieving through For each loop");
        for(Object i : listOfCity)
        {
            System.out.println(i);
        }
        System.out.println("\nRetrieving through Enumeration <E> interface");
        Enumeration<String> ele = listOfCity.elements();
        while(ele.hasMoreElements())
        {
            System.out.println(ele.nextElement());
        }

        System.out.println("\nRetrieving through Iterator<E> Interface :");
        Iterator<String> itr = listOfCity.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }
        System.out.println("\nRetrieving through ListIterator<E> Interface :");
        ListIterator<String> listr = listOfCity.listIterator();
        while(listr.hasNext())
        {
            System.out.println(listr.next());
        }
        System.out.println();
        System.out.println("Retrieving through list iterator reverse");
        while(listr.hasPrevious())
        {
            System.out.println(listr.previous());
        }

    }
}
