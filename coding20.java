package com.Coding;
interface FuelEfficiency{
	public void showAnalog();
}
abstract class vehicle1{
	final String brand="BMW";
	abstract public void showMiles();
	public void concrete() {
		System.out.println("concrete methos in abstract class");
	}
}
class car1 extends vehicle1 implements FuelEfficiency{

	@Override
	public void showAnalog() {
		System.out.println("fuel analog");
		
	}

	@Override
	public void showMiles() {
		System.out.println("show miles");
		
	}
	
}
public class coding20 {

	public static void main(String[] args) {
		car1 c = new car1();
		c.showAnalog();
		c.showMiles();
		System.out.println("final variable: "+c.brand);

	}

}
