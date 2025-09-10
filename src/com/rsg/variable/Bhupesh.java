package com.rsg.variable;

public class Bhupesh {
	
	static String goingon = "Kashi";
	
	static String travellingin = "Train";
	
	static String travellingwith = "Rinki";
	
	String place;
	
	int person;
	
	public Bhupesh(String place,int person) {
		
		this.place=place;
		
		this.person=person;
	}

	public static void main(String[] args) {
		
		Bhupesh b1 = new Bhupesh("Varanasi",2);
		
		Bhupesh b2 = new Bhupesh("Prayagraj",2);
		
		System.out.println(goingon+","+travellingin+","+travellingwith+","+b1.place+","+b1.person);
		
		System.out.println(goingon+","+travellingin+","+travellingwith+","+b2.place+","+b2.person);
	}
	
}
