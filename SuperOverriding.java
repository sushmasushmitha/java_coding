package com.Coding;
class vehicle{
	public void start() {
		System.out.println("vehicle car");
	}
}
class car extends vehicle{
	@Override
	public void start() {
		super.start();
	}
}
public class SuperOverriding {

	public static void main(String[] args) {
	vehicle v = new car();
	v.start();
	}

}
