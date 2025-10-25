package com.Coding;
interface shape{
	
	public void area();
}
class circle implements shape{

	@Override
	public void area() {
		System.out.println("circle area");
		
	}
	
}
class rectangle implements shape{

	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("rectangle area");
		
	}
	
}
public class Coding1 {

	public static void main(String[] args) {
		shape s = new circle();
		s.area();
		shape s1=new rectangle();
		s1.area();
		// TODO Auto-generated method stub

	}

}
