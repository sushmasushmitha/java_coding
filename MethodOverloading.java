package com.Coding;


class Calculator{
	public void add(int a,int b) {
		System.out.println("cal sum with 2 : "+(a+b));
		
	}
	public void add(int c,int d,int e) {
		System.out.println("cal sum with 3 : "+(c+d+e));
	}
	public void add(double p,double q) {
		System.out.println("cal sum with double : "+(p+q));
	}
	
}
public class MethodOverloading {

	public static void main(String[] args) {
		
		Calculator c = new Calculator();
		c.add(20,90);
		c.add(20, 30,90);
        c.add(12.5,78.3);
	}

}
