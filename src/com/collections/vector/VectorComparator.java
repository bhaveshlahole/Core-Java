package com.collections.vector;

import java.util.Collections;
import java.util.Vector;

public class VectorComparator {
    public static void main(String[] args) {

        Vector<Integer> lists = new Vector<>();

        lists.add(800);
        lists.add(200);
        lists.add(1500);
        lists.add(400);

        System.out.println(lists);


        Collections.sort(lists);
        System.out.println("By using collections.sort() : "+lists);

        Collections.sort(lists,(i1,i2) -> i2.compareTo(i1));
        System.out.println("BY using (i1,i2)-> i2.compareTo(i1) Descending order : "+lists);

        lists.sort((i1,i2) -> Integer.compare(i2,i1));
        System.out.println("Sorting by new technique : "+lists);

    }
}
