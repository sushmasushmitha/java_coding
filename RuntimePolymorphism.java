package com.Coding;
class shapes{
	public void draw() {
		System.out.println("super class draw method");
	}
}
class circles extends shapes{
	@Override
	public void draw() {
		System.out.println("circle class draw");
	}
}
class square extends shapes{
	@Override
	public void draw() {
		System.out.println("sqaure class draw");
	}
}
class triangle extends shapes{
	@Override
	public void draw() {
		System.out.println("triangle class draw");
	}
}
public class RuntimePolymorphism {
	public static void main(String[] args) {
		shapes s = new circles();
		shapes s1= new square();
		shapes s2=new triangle();
		s.draw();
		s1.draw();
		s2.draw();
	}

}
