package com.rsg.variable;

public class VarargmethodDemo {
	
	public static void main(String[] args) {
		
		   m1();
		
		   m2(1);
		   
		   m3(1,2);
		   
		   m4(1,2,3);
		
	}
	
	public static void m1() {
		
		System.out.println("m1 with zero argument :"+0);
	}
	
	public static void m2(int a) {
		
		System.out.println("m2 with one argument :"+a);
	}
	
	public static void m3(int a,int b) {
		
		System.out.println("m3 with two argument :"+a+b);
	}
	
	public static void m4(int a,int b,int c) {
		
		System.out.println("m4 with three argument :"+a+b+c);
	}

}
