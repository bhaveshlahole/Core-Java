package com.collections.vector;


import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

record Trainer(Integer id, String name)
{

}
public class VectorasIteratorMethod {
    public static void main(String[] args) {

        Vector<Trainer> listOfTrainer = new Vector<>();
        listOfTrainer.add(new Trainer(111,"scott"));
        listOfTrainer.add(new Trainer(555,"Harry"));
        listOfTrainer.add(new Trainer(333,"john"));

        listOfTrainer.add(new Trainer(222,"Alen"));

        System.out.println("Original Objects :");
       for(Trainer list : listOfTrainer)
       {
           System.out.println(list);
       }

        System.out.println();
        System.out.println("Sorting based on the name : ");
        System.out.println();
       listOfTrainer.sort((i1,i2) -> i1.name().compareTo(i2.name()));
       for(Trainer list : listOfTrainer)
       {
           System.out.println(list);
       }

        System.out.println();

        System.out.println();
        System.out.println("Enumeration as Iterator");
        Enumeration<Trainer> elements = listOfTrainer.elements();
        Iterator<Trainer> itr = elements.asIterator();
        itr.forEachRemaining(System.out :: println);

    }
}
