package com.collections.vector;
import java.util.*;
import java.util.Collections;
public class ComparableInVector {

    record Product(Integer id , String name, Double price) implements Comparable<Product>
    {
        @Override
        public int compareTo(Product p2)
        {
            return Double.compare(this.price(),p2.price());
        }
    }
    public static void main(String[] args) {
    Vector<Product> listOfProduct = new Vector<>();
    listOfProduct.add(new Product(333,"Camera",2500D));

    listOfProduct.add(new Product(111,"Mobile",5400D));
    listOfProduct.add(new Product(222,"Laptop",9600D));

        System.out.println("Original Data : ");
        for(Product product : listOfProduct)
        {
            System.out.println(product);

        }

        Collections.sort(listOfProduct);
        System.out.println("Sort Product Object based on the Price :");
        for(Product product : listOfProduct)
        {
            System.out.println(product);
        }
    }
}
