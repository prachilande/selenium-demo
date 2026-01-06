package com.automation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		
		//check if array  is multiple of 2
		
		int [] two = {1,2,3,4,5,6,9,79,65,44};
		
		for(int i=0;i<two.length;i++) {
			
			if (two[i] % 2 ==0)
			{
				System.out.println(two[i] + ": number is even");
			}
			else {
				System.out.println(two[i]+ ": number is odd");
			}
		}
		
		/*
		 An ArrayList in Java is a resizable array implementation of the List interface. It allows you to store, access, and manipulate a dynamic list of objects.

Key points:

Elements are ordered and can be accessed by index (starting from 0).
It can grow or shrink in size automatically.
Allows duplicate elements.
Not synchronized (not thread-safe by default).

		*/
		ArrayList<String> a = new ArrayList<String>();
		a.add("Prachi");
		a.add("Suresh");
		a.add("Lande");
		a.add("Katol");
		System.out.println(a.get(3));
		
		for(int i = 0;i<a.size();i++) {
			
			System.out.println(a.get(i));
		}
		
        for (String name1 : a)
        {System.out.println(name1);}
        
        //item is present in ArrayList
        
        System.out.println(a.contains("Prachi"));
        
        //normal array to convert it into arraylist
        
        String[] demo = {"Rahul","Shetty"};
        List<String> nameArrayList = Arrays.asList(demo);
        nameArrayList.contains("Rahul");
	}

}
