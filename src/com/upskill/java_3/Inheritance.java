package com.upskill.java_3;

public class Inheritance extends ParentInheritance {

    public static void main(String[] args) {
        
        Inheritance obj = new Inheritance();
        
        obj.annualIncome();       // inherited from ParentIncome
        weeklyIncome();           // static method from ParentIncome
        obj.location();           // inherited from ParentIncome
        obj.customMessage();      // method from this class
    }
    
    public void customMessage() {
        System.out.println("This is the child class - Inheritance.");
    }
}
