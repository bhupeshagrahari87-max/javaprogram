package com.rsg.variable;

public class VarargmethodDemo2 {
	
	public static void main(String[] args) {
	
	b1(0);
	
	b1(10);
	
	b1(10,20);
	
	b1(10,20,30);

}

public static void b1(int...x) {
	
	int sum = 0;
	
	for(int y:x) {
		
		sum = sum+y;
		
	}
	
	System.out.println("Var argument is sum is :"+sum);
	
}


}
