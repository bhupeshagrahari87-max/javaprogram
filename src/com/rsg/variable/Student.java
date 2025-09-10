package com.rsg.variable;

public class Student {
	
	String name = "Bhupesh";
	
	int percentage = 75;
	
	int marks = 450;
	
	public static void main(String[] args) {
		
		Student s1 = new Student();
		
		System.out.println("The performance of class 10 in marksheet:"+s1.name+","+s1.percentage+","+s1.marks);
		
		Student s2 = new Student();
		
		        s2.name = "Rinki";
		        
		        s2.percentage = 80;
		        
		        s2.marks = 480;
		        
		System.out.println("The performance of class 10 in marksheet:"+s2.name+","+s2.percentage+","+s2.marks);        
	}

}
