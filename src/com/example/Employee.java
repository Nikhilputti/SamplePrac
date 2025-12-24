package com.example;

public class Employee {
	
	private String name;
	
	private String dept;
	
	public Employee(String name, String dept) {
		this.name = name;
		this.dept = dept;
	}
	
	
	public String getName(){
		return name;
	}
	
	public String getDept() {
		return dept;
	}


	@Override
	public String toString() {
		return "Employee [name=" + name + ", dept=" + dept + "]";
	}


	public void setName(String name) {
		this.name = name;
	}


	public void setDept(String dept) {
		this.dept = dept;
	}
	
	
	
//	public String toString() {
//		return name;
//	}

}
