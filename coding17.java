package com.Coding;
interface Warranty{
	void showWarranty();
}
abstract class Appliance implements Warranty{
	abstract public void turnOn();
	final void powerSource() {
		System.out.println("appliance abstract method");
	}
}
class WashingMachine extends Appliance implements Warranty{

	@Override
	public void turnOn() {
		System.out.println("washing machine turn on");
		
	}

	@Override
	public void showWarranty() {
		// TODO Auto-generated method stub
		System.out.println("show warranty of washingmachine");
		
	}	
}
public class coding17 {

	public static void main(String[] args) {
		WashingMachine m = new WashingMachine();
		m.turnOn();
		m.showWarranty();

	}

}
