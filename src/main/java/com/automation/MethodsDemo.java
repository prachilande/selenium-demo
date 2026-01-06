package com.automation;

public class MethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//public,private is an access modifier-->If I want to access any method in class then we need to call ki by creating object
		//new - create space in memory for object
	MethodsDemo d = new MethodsDemo();
		String name = d.getData();
		System.out.println(name);
		//Created object for different class
		MethodsDemo2 d2 = new MethodsDemo2();
		d2.getData();
		getData3();//as this is static so no need to create object we can directly call method
	}
	
	public String getData() {
		
		//if here in this method we add static then this method belong to same class and not object
		
		System.out.println("Hll wld");
		return "prachi lande";
	}
	
	public static String getData3() {
		
	 System.out.println("Hello");
	 return "hi";
	}
	

}
