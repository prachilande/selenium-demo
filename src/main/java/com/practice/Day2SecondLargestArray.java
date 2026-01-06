package com.practice;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Day2SecondLargestArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);//create scanner object to read input from console
		
		System.out.println("Enter size of an array");
		
		int size = sc.nextInt();  //read no of element in an array
		
	    //Array creation--create an integer array 
		 int[] arr = new int[size];
		 
		 //Temporary variable --Used to swap array element during sorting 
		 
		 int temp=0;
		 
		 //Reading array  element-->stores-entered values into array
		  
		 for(int i =0;i<arr.length;i++) {
			 arr[i]=sc.nextInt(); //Stores user-entered values into the array.
         
			 //🔹 Sorting Logic (Manual Sorting)
         
//Compares every element with the next elements.
			 for(int j=0;i<arr.length;i++) {
				 for(int k=j+1;k<arr.length;k++) {
					 if (arr[j]>arr[k]) {
						//Compares every element with the next elements.
 //🔹 Swapping Logic

						 temp=arr[j];
						 arr[j]=arr[k];
						 arr[k]=temp;
						 
	// Swaps values to sort array in ascending order.
					 
						 int largest = arr[arr.length - 1];
							 
						// 🔹 Scanner Close
						 sc.close();	 
						 
						 }
						 
					 }
					 
				 }
				 
				 
			 }
			 
			 
		 }
		 
		 
		 
		
			

	
	

}
