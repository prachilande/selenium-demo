package com.practice;

import java.util.Scanner;

public class RemoveDuplicateString {

	public static void main(String[] args) {

		String str = "dddeee";
		
	char [] ch = str.toCharArray();
	
	for(int i = 0;i<ch.length;i++) {  //e.g 0 position we have c 
		int count = 1;
		for(int j =i+1;j<ch.length;j++) {//0+1 position 1 we have h so we will compare both
			
			if(ch[i]==ch[j]) {
				count++;
				System.out.println(ch[i] +"-"+count);
			}
		}
		

	}
		
		
		
		
	}

}
