package com.upskill.java_4;

public class Encapsulation {

		// Encapsulation used to hide the data using setter and getter method
		
		private String name = "Upskill Consultancy";
		private int ssn  = 123456789;
		private String username = "siam";
		
		//  Setter Method - name						// get the data, Write
		public void setName(String value){
			name = value;
		}
		
		// Getter Method - name							// get the data, Read
		public String getName(){
			return name;
		}
		
		//  Setter Method - name						// get the data, Write
		public void setSSN(int value){
			ssn = value;
		}
		
		// Getter Method - username							// get the data, Read
		public String getUserName(){
			return username;
		}
		
		public static void main(String[] args){
			Encapsulation obj = new Encapsulation();
			
			obj.setName("Upskill Consultancy");
			System.out.println(obj.getName());
			
			obj.setSSN(123456789);
			
			System.out.println(obj.getUserName());
		}
}
