package com.student;

public class Student {

	private String name;
	private String email;
	private String course;
	private String mobile;
	
	//Constructor
	
	public Student(String name, String email, String course, String mobile) {
		
		this.name = name;
		this.email = email;
		this.course = course;
		this.mobile = mobile;
	}
	
	//Gettter and Setter
	
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getCourse() {
		return course;
	}
	public String getMobile() {
		return mobile;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	
}
