package com.patterns;
import java.util.*;
public class DownPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to print pyramid : ");
        int num = sc.nextInt();
        for(int row =1; row <= num ; row++)
        {
            for(int col =1; col <= row-1; col++)
            {
                System.out.print("");
            }
            for(int col = 1; col <= 2*num -2*row+1 ; col++)
            {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
