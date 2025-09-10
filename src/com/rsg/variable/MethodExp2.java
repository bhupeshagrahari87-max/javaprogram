package com.rsg.variable;

public class MethodExp2 {
	
	public int add (int x,int y) {
		
		return x+y;
		
	}
	
	public static void main(String[] args) {
		
		MethodExp2 ram = new MethodExp2();
		
		int sum = ram.add(444,555);
		
		System.out.println(sum);
	}

}
