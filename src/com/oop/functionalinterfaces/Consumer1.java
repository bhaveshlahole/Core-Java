package com.oop.functionalinterfaces;

import java.util.function.Consumer;

record Product(Integer id, String name,Double price)
{

}
public class Consumer1 {
    public static void main(String[] args) {
        Consumer<Product> c1 = prod ->
        {
            System.out.println("Product Id is : "+prod.id());
            System.out.println("Product Name is : "+prod.name());
            System.out.println("Product Price is : "+prod.price());
        };

        c1.accept(new Product (111,"Laptop",9500D));
    }
}
