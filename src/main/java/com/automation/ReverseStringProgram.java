package com.automation;

public class ReverseStringProgram {

	public static void main(String[] args) {
     
		
		String [] reverse = {"Capgemini","Airoli","Mumbai"};
		 
		for(int i=reverse.length-1;i>=0;i--) 
		{
			String reverseS = reverse[i];
			
		//  System.out.println(reverse[i]);
			   for(int j=reverseS.length()-1;j>=0;j--) {
				   
				   System.out.print(reverseS.charAt(j));
			   }
			   System.out.println();
			  
		  
		}
		
		
	}

}
