package com.oop.concepts;

public class BlankFinalFiled1 {
    public static void main(String[] args) {
        Bank obj = new Bank();
        System.out.println("Blank Final Field Can be Initialized by NSB : "+obj.balance);

    }
}
class Bank
{
     final double balance; // Blank final field
    {
        balance = 12560.6;
    }
}