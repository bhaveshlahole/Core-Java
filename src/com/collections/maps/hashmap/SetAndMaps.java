package com.collections.maps.hashmap;
import java.util.*;

// Creating the Student Record
record Student(Integer id , String name)
{}
public class SetAndMaps {
    public static void main(String[] args) {
        // Creating the HashMap
        HashMap<Integer,String> newmap1 = new HashMap<>();
        HashMap<Integer,String> newmap2 = new HashMap<>();

        newmap1.put(1,"OCJP");
        newmap1.put(2,"is");
        newmap1.put(3,"best");


        newmap2.put(4,"exam");
        newmap2.put(5,"by oracle");
        // Printing the Map objects after putAll()
        System.out.println("By Using putAll() method : ");
        newmap1.putAll(newmap2);
        System.out.println(newmap1);
        System.out.println();
        // Printing all the keys using keySet()
        System.out.println("------- Printing Keys ----------");
        Set<Integer> keySet = newmap1.keySet();
        System.out.println("All the Keys : "+ keySet);
        // Printing all the values using values()
        System.out.println();
        System.out.println("--------- Printing Values --------");
        Collection<String> values = newmap1.values();
        System.out.println("All the Values in map2 : "+values);
        System.out.println();

        // Creating the HashMap for Students

        HashMap<Student,String> studentMap = new HashMap<>();
        studentMap.put(new Student(111,"Scott"),"Hyderabad");
        studentMap.put(new Student(222,"Smith"),"Hyderabad");
        studentMap.put(new Student(333,"Allen"),"Hyderabad");
        studentMap.put(new Student(444,"Black"),"Hyderabad");
        // Printing the HashMaps custom objects
        System.out.println("----------- Printing Records -----------");
        HashMap<Student, String> duplicateMap = new HashMap<>(studentMap);
        duplicateMap.forEach((k,v)-> System.out.println(k+" : "+v));
    }
}
