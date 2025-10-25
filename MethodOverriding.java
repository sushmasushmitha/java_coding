package com.Coding;
class Animal{
	public void sound() {
		System.out.println("parent class animal");
	}
}
class dog extends Animal{
	@Override
	public void sound() {
		System.out.println("sub class dog");
	}
}
class cat extends Animal{
	@Override
	public void sound() {
		System.out.println("sub class cat");
	}
}
public class MethodOverriding {

	public static void main(String[] args) {
		Animal a = new dog();
		a.sound();
		Animal a1 = new cat();
		a1.sound();
		// TODO Auto-generated method stub

	}

}
