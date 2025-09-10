package com.rsg.variable;

public class MethodmixDemo {

	public static int mix(int a,int b,int c,int d) {
		
		return(a+b-c*d);
	}
	
	public static void main(String[] args) {
		
		int u = MethodmixDemo.mix(9,7,8,5);
		
		System.out.println(u);
	}

}
