package com.Coding;
class A{
	public void add(float a,float b) {
		System.out.println("compile time: "+(a+b));
	}
	public void add(int p,int q) {
		System.out.println("compile time: "+(p+q));
	}
	public void display() {
		System.out.println("parent class display...");
	}
}
class B extends A{
	@Override
	public void display() {
		System.out.println("run time polymorphism child class display");
	}
}
public class coding19 {

	public static void main(String[] args) {
		
        A a = new A();
        a.add(12.4f, 23.8f);
        a.add(23, 32);
        A a1=new B();
        a1.display();
	}

}
