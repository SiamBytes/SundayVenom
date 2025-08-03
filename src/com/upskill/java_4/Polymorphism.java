package com.upskill.java_4;

import com.upskill.java_1.Methodtype;

public class Polymorphism extends Methodtype {

	public static void main(String[] args) {
		// Polymorphism
		
		//car(7);
		
		Polymorphism obj = new Polymorphism();
		obj.annualIncomeVoid();
	}
	
	public void annualIncomeVoid(){
		int calculateAnnualIncome = hourlyIncome * 2000;
		int rent = 2500;
		int bonus = 13500;
		int sideHussle = 24000;
		int newIncome = calculateAnnualIncome + rent + bonus + sideHussle;
		System.out.println("My New Annual Income = " + newIncome);
		
	}
	
	public static void car(){
		System.out.println("My car is Tesla !");
	}
	
	public static void car(int seat){
		System.out.println("My car has Seat : " + seat);
	}
	public static void car(String color){
		System.out.println("My car has Color : " + color);
	}
	public static void car(int door, float hp){
		System.out.println("My car has Door : " + door + ", It has hp : " + hp );
	}
	

}
