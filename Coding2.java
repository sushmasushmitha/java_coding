package com.Coding;
interface Printable{
	public void print();
}
interface Showable{
	public void show();
}
class Documents implements Printable,Showable{

	@Override
	public void show() {
		System.out.println("documents show");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void print() {
		System.out.println("documents print");
		// TODO Auto-generated method stub
		
	}
	
}
public class Coding2 {

	public static void main(String[] args) {
		Printable p;
		Showable s;
		p=new Documents();
		s=new Documents();
		p.print();
		s.show();
		
		// TODO Auto-generated method stub

	}

}
