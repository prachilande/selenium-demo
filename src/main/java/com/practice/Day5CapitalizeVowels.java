package com.practice;

public class Day5CapitalizeVowels {

	public static void main(String[] args) {
		
		//prachi
		//prAchI

		String s = "prachi";
		
		StringBuffer sb = new StringBuffer(s);// as we are doing operation on same string
		
		for(int i = 0;i<sb.length();i++) {
			
			char ch = sb.charAt(i);
			
			if(ch =='a'||ch =='e'||ch =='i'||ch =='o'||ch =='u' ) {
				
				 sb.setCharAt(i,Character.toUpperCase(ch));

				
			}
			
			
		}
		System.out.println(sb.toString());;
		
		
	}

}
