package com.arrays;


import java.util.Arrays;

public class WaysToInitilizeArrays {

	public static void main(String[] args) {
        //IO.println("");
		int[] arr1 = new int[3];
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;

        System.out.println("Retrieving the array using ordinary for loop");
        System.out.println();



        for (int j : arr1) {
            System.out.print(j + " ");
        }

		int []arr2 = new int[] {100,200,300};

        System.out.println("Retrieving the array using for each loop");
        System.out.println();

		for(int i : arr2)
		{
            System.out.println(i + " ");
		}

        System.out.println("Retrieving the array using for each loop");

		int[] arr3 = {1000,2000,3000};
        System.out.println(Arrays.toString(arr3));
        System.out.println("Completed.");

	}

}

