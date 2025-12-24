 package com.example5;

public class GrpingByTwoFields {

	private String name;
	private int age;
	private String location;
	private String gender;
	
	
	
	
	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getLocation() {
		return location;
	}


	public String getGender() {
		
		return gender;
	}

	
	
	public GrpingByTwoFields(String name, int age, String location, String gender) {
		super();
		this.name = name;
		this.age = age;
		this.location = location;
		this.gender = gender;
	}

	
	
}
