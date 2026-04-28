package com.example.school;

public class Student {
	String name;
	int grade;
	
	public Student(String name,int grade) {
		this.name = name;
		this.grade = grade;
	}
	
	public void introduce() {
		System.out.println("私の名前は" + name + "です。");
		System.out.println("年齢は" + grade + "です。");
	}

}
