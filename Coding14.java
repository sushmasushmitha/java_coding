package com.Coding;
interface payment{
	void makePayment(double amount);
}
abstract class UPIPayment implements payment{
	abstract void appName();
}
class googlepay extends UPIPayment{
	void appName() {
		System.out.println("using google pay");
	}

	@Override
	public void makePayment(double amount) {
		appName();
		// TODO Auto-generated method stub
		System.out.println("payment "+amount);
		
	}
}
class phonepe extends UPIPayment {

	@Override
	public void makePayment(double amount) {
		appName();
		System.out.println("payment with phonepe+ "+amount);
		// TODO Auto-generated method stub
		
	}

	@Override
	void appName() {
		// TODO Auto-generated method stub
		System.out.println("using phonepe");
		
	}
	
}
public class Coding14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		payment gpay = new googlepay();
		gpay.makePayment(500);
		payment phonepe = new phonepe();
		phonepe.makePayment(600);

	}

}

