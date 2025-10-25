package com.Coding;
class student{
	private int id;
	private String name;
	private double marks;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
}
public class Encapsulation {

	public static void main(String[] args) {
		student s = new student();
		s.setId(56);
		s.setName("sushma");
		s.setMarks(98);
		System.out.println("id: "+s.getId()+" \n"+"name: "+s.getName()+" \n"+"marks: "+s.getMarks());
		// TODO Auto-generated method stub

	}

}
