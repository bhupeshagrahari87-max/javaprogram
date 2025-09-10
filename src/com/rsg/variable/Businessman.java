package com.rsg.variable;

public class Businessman {
	
	int price;
	
	String almond;
	
	public Businessman(int price,String almond) {
		
		this.price=price;
		
		this.almond=almond;
	}
	
	public static void main(String[] args) {
		
		Businessman b1 = new Businessman(800,"Truenuts");
		
		Businessman b2 = new Businessman(2000,"Mamra");
		
		System.out.println(b1.price+","+b1.almond);
		
		System.out.println(b2.price+","+b2.almond);
	}

}
