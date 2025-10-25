package com.Coding;
abstract class bank{
	abstract public double getRateOfInterest();
}
class SBI extends bank{

	@Override
	public double getRateOfInterest() {
		// TODO Auto-generated method stub
		return 6.5;
		
	}
	
}
class HDFC extends bank{

	@Override
	public double getRateOfInterest() {
		// TODO Auto-generated method stub
		return 7.2;
		
	}
	
}
public class Coding3 {

	public static void main(String[] args) {
		bank b;
		b=new SBI();
		System.out.println("sbi bank intrest:"+b.getRateOfInterest());
		b=new HDFC();
		System.out.println("hdfc bank intrest:"+b.getRateOfInterest());	
		// TODO Auto-generated method stub

	}

}
