package com.collections.set.hashset;
import java.util.*;

public class HashSet1 {
    public static void main(String[] args) {
        Set<Integer> hs1 = new HashSet<>();
        hs1.add(10);
        hs1.add(20);
        hs1.add(30);
        hs1.add(40);
        hs1.add(null);
        hs1.forEach((num) -> System.out.println(num));
        hs1.forEach(System.out::println);
    }
}
