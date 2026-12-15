package com.oop.concepts;

public class ThisKeyWord {
    public static void main(String[] args) {
        Product p1 = new Product(101,"Scott",123.45);
        p1.displayData();
    }
}
class Product
{
    int id;
    String name ;
    double price;

    Product(int id, String name, double price)
    {
        this.id = id;

        this.name = name;
        this.price = price;
    }

    public void displayData()
    {
         System.out.println("Product Id is : "+id);
        System.out.println("Product Name is : "+name);
        System.out.println("Product Price is : "+price);

    }
}