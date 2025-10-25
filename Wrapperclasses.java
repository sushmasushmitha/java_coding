package com.Coding;

	
public class Wrapperclasses {

	public static void main(String[] args) {
		//autoboxing
		int a=15;
		Integer i=a;
		System.out.println("autoboxing: "+i);
		//manual boxing
		double d=23.7;
		Double d1=Double.valueOf(d);
		System.out.println(" manual boxing: "+d1);
		//unboxing-non primitive to primitive
		Integer i1=24;
		int a1= i1.intValue();
		System.out.println("manual unboxing: "+a1);
		//manual unboxing
		
		Integer i2=85;
		int i3=i2;
		System.out.println("automatic unboxing: "+i3);
		
	}

	}


