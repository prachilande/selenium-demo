package com.practice;

public class Day6Factorial {

	public static void main(String[] args) {

		int n =7;
		long result = 1;
		int temp;
		
				for(int i =1;i<=n ;i++)
				  
				{
				  
					temp = i  ; //1*1 = 1, temp1 * 
				  
				  result = result * temp; 
				   System.out.println(result);
				  
				   //i = 1 → temp = 1 → result = 1 * 1 = 1
				  // i = 2 → temp = 2 → result = 1 * 2 = 2
						//   i = 3 → temp = 3 → result = 2 * 3 = 6

				}
		
	}

}
