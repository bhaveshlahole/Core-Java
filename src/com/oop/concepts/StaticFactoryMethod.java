package com.oop.concepts;

import java.util.Scanner;

public class StaticFactoryMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Book Title : ");
        String title = sc.nextLine();
        System.out.println("Enter Book Author : ");
        String author = sc.nextLine();
        Book book = Book.getData(title,author);
        System.out.println(book);

    }
}





class Book
{
    private String title;
    private String author;

   private Book(String title, String author)
    {
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book[" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ']';
    }

    static Book getData(String title , String author)
    {
        Book b1 = new Book(title,author);
        return b1;
    }
}