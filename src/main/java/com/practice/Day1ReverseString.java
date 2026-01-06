package com.practice;
import java.util.Scanner;

public class Day1ReverseString {

	public static void main(String[] args) {
        String sc;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the value of String");
		
		sc= scanner.nextLine();
		 //This reads a full line of text from the user (until they press Enter) and stores it in the variable sc
		System.out.println("Reverse String");
		
		for(int i =sc.length()-1;i>=0;i--) {
			
			
			System.out.println(sc.charAt(i));
		}
			 
			 
			
	}

}
