package com.practice;

public class Day3ReverseStringPreservingSpace {

	public static void main(String[] args) {
		
		
		//A StringBuffer in Java is a mutable (changeable) sequence of characters, allowing you to add, delete, or modify content without creating a new object each time, unlike the immutable String class. It's efficient for frequent string manipulations (like appending or inserting) and is thread-safe due to its synchronized methods, making it ideal for multi-threaded applications where data consistency is crucial. 

		//The method sb.toString() is used in Java and C# to retrieve the current character sequence stored in a StringBuilder (or StringBuffer in Java) object as an immutable String object. 
		
		//The main difference between StringBuffer and StringBuilder in Java is that StringBuffer is thread-safe (synchronized) and slower, while StringBuilder is not thread-safe (non-synchronized) and faster. Both classes are used for creating mutable strings, meaning their contents can be modified without creating a new object in memory for every change, unlike the immutable String class. 
		
		String str = "Hey Hi hello";
		System.out.println(str);
		String temp = str.replace(" ","");//HeyHihello
		StringBuffer sb = new StringBuffer(temp);
		sb.reverse();//ollehihyeh
		System.out.println(sb);
		System.out.println();
		
		for(int i=0;i<str.length();i++ )//checking lenght if original string
		{
			if(str.charAt(i)==' ') {            //The charAt() method is used to access a single character at a specific position (index) within a string
				sb.insert(i," ");
			}
			
		}
		System.out.println(sb.toString());
		 
	}

}
