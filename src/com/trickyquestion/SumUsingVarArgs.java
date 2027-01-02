package com.trickyquestion;
/*
* Write a program to find out sum and largest number using var args
* */
public class SumUsingVarArgs {
    public static void main(String[] args) {
        sum(10,50);
    }
    // declaring a method which accept var args as a parameter
    public static void sum(int ...arr){
        // Finding the sum and largest number
        int sum = 0;
        int largest = arr[0];

        for(int i : arr){
            if(i > arr[0]){

                largest = i;
            }
            sum = sum+i;
        }
        System.out.println("Sum is : "+sum);

        System.out.println("Largest number is : "+largest);
    }
}
