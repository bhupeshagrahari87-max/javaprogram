package com.rsg.variable;

public class Contracter {
	
	int quantity;
	
	int rate;
	
	String cement;
	
	public Contracter(int quantity,int rate,String cement){
		
		this.quantity=quantity;
		
		this.rate=rate;
		
		this.cement=cement;
	}
	
	public static void main(String[] args) {
		
		Contracter c1 = new Contracter(25,350,"Ambuja");
		
		Contracter c2 = new Contracter(35,425,"ACC Gold");
		
		System.out.println("The Contracter is purchasing of cement:"+c1.quantity+","+c1.rate+","+c1.cement);
		
		System.out.println("The Contracter is purchasing of cement:"+c2.quantity+","+c2.rate+","+c2.cement);
	}

}
