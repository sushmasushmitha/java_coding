package com.Coding;
class cal{
	public void sum(double s1,double s2) {
		System.out.println("type promotion in method overloading:"+(s1+s2));
	}
}
public class TypePromotion {

	public static void main(String[] args) {
		cal c= new cal();
		c.sum(10,50);

	}

}
