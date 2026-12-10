package com.collections.vector;

import java.util.Vector;

public class AdditionOfNumbers {
    public static void main(String[] args) {
        Vector<Integer> nums = new Vector<>(10,2);
        nums.add(100);
        nums.add(200);
        nums.add(300);
        nums.add(400);
        int sum = 0;
        for(Integer i : nums)
        {
            sum = sum + i;


        }
        System.out.println("Sum of vector Elements is : "+sum);
    }

}
