package com.collections.vector;
import java.util.*;
public class VectorUsingList {
    public static void main(String[] args) {
        List li = new Vector();
        li.add(1);
        li.add("one");
        li.add(12.5);
        li.add("albha@124");

        for(Object i : li)
        {
            System.out.println(i);
        }
    }
}
