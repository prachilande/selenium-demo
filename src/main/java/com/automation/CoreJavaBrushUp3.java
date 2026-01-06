package com.automation;

public class CoreJavaBrushUp3 {

public static void main(String[] args) {
	
	//string is object that represent sequence of character//String literal
	//Here it 1st check if any same value already exist then refer old one and don't create new space in memory 
	String sa = "Prachi Lande";
	String s1 = "Prachi Lande";
	String s2 = "hello";
	
	//new --.it directly create new memory space with new object
	String s3 = new String ("Welcome");
	String s4 = new String ("Welcome");
	
	String s = "Prachi Suresh Lande";
	String [] splittedString = s.split("Suresh");//to split the string by crating array of string
	System.out.println(splittedString[0]);
	//System.out.println(splittedString[1]);
	System.out.println(splittedString[1].trim()); // to remove spaces one left and right
	//System.out.println(splittedString[2]);
    for (int i = 0;i<s.length();i++) {
    	//charAt(0) - gives character present at that index
    	System.out.println(s.charAt(i));
    	
    }
	
	
	
	 String ab = "Capgemini Mumbai pvt";
	 String[] splitstring = ab.split("Mumbai");
	 System.out.println(splitstring[0]);
	 System.out.println(splitstring[1].trim());//use dot(.) and use trim function
	// System.out.println(splitstring[2]);
///Reverse Strin/g
	  String lastname = "pl Lande Kb";
	  String [] lastname1 = lastname.split("Lande");
	  System.out.println(lastname1[0]);
	  System.out.println(lastname1[1].trim());
	  
	  for(int i=lastname.length()-1;i>=0;i--) 
	  {
		  System.out.println(lastname.charAt(i));
	  }
	  


}



}