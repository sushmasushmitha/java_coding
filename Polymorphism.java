package com.Coding;
class Employee {
	public double salary;
	Employee(){
		
	}
	public double calculateSalary() {
		return 0.0;
	}
}
class developer extends Employee{
     developer(double salary){
		this.salary=salary;
	}
	@Override
	
	public double calculateSalary() {
		return salary;
	}
}
class Manager extends Employee{
	Manager(double salary){
		this.salary=salary;
	}
	@Override
	public double calculateSalary() {
		return salary;
	}
}
public class Polymorphism {

	public static void main(String[] args) {
		Employee e1=new developer(40000);
		Employee e2 = new Manager(100000);
		System.out.println("developer salary: "+e1.calculateSalary());
		System.out.println("manager salary: "+e2.calculateSalary());

	}

}
