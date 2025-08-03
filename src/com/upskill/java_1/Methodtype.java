package com.upskill.java_1;

public class Methodtype {

	
	/* Types of Methods
	 
	  1. Void Method
	  2. Static Method
	  3. Return Method
	 
	 */
	
	public static void main(String[] args) {
		
		Methodtype obj = new Methodtype();
		obj.annualIncomeVoid();
		
		weeklyIncomeStatic();
		
		System.out.println("My Monthly Income = " + obj.monthlyIncomeReturn());
	}
	
	public static int hourlyIncome = 65;
	
	//Void Method
	public void annualIncomeVoid(){
		int calculateAnnualIncome = hourlyIncome * 2000;
		System.out.println("My Annual Income = " + calculateAnnualIncome);
		
	}
	
	//Return Method
	public int monthlyIncomeReturn(){
		int calculateMonthlyIncome = hourlyIncome * 200;
		return calculateMonthlyIncome;
		
	}
	
	//Static Method	
	public static void weeklyIncomeStatic(){
		int calculateweeklyIncome = hourlyIncome * 40;
		System.out.println("My Weekly Income = " + calculateweeklyIncome);
	}
}
