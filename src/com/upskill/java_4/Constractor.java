package com.upskill.java_4;


public class Constractor {
	/*Constructor is instance of class, method same as class name, java will execute constructor first
	- 	Constructor cannot be static or override nor void or return type.
	- 	Default Constructor : No constructor is initialized
	- 	Parameterized Constructor : Add different signature
	-	Constructor overloading : Different signature
	*/	
	
	
		String studentName;
		int studentAge;
		
	
	public Constractor(String name){
		studentName = name;
	}
	
	public Constractor(int age){
		studentAge = age;
	}
	
	public Constractor(String name, int age){
		studentName = name;
		studentAge = age;
	}
	
	public static void main(String[] args){
		
		Constractor obj  = new Constractor("Happy");
		Constractor obj2 = new Constractor(24);
		Constractor obj3 = new Constractor("Mahfuz", 26);
		
		System.out.println(obj3.studentName);
		System.out.println(obj3.studentAge);
		
	}
}
