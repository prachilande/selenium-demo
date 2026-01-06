package com.automation;

public class CoreJavaBrushUp1 {

	public static void main(String args[]) {

		
		int myNum = 7;
		String website = "Rahul Shettu Academy";
		char letter = 'r';
		double dec = 54.99;
		boolean b = true;
		System.out.println(myNum+ ":is the value of system variable");
		//Array- 
		//to store multiples variable
		
		int [] arr = new int[6];//use if we don't know the values
		
				arr[0] = 1;
				arr[1] = 1;
				arr[2] = 1;
				arr[3] = 1;
				arr[4] = 1;
				arr[5] = 1;
				
				int []arr2 = {1,2,7,10};// if we know the values
				//System.out.println(arr2[3]);
				
				//for loop
				
			for (int i=0;i<arr2.length;i++)
			{
				System.out.println(arr2[i]);
			}
				
			String [] name= {"prachi","suresh","lande"};
			
			for (int j=0;j<name.length;j++)
			{
				System.out.println(name[j]);
			}
		
			//new function same result as previous one use for list of arrays 
			
			for (String s: name)
			{
				System.out.println(s);
				}
			for (int n : arr2) {}
	}

}
