package com.example.service;

import com.example.model.Student;

public class StudentService {
	
	public String create (Student student) {
		return "私の名前は"+student.getName()+"です。"+student.getAge()+"歳です。";
	}
	
	public void print(Student student) {
		System.out.println(create(student));
	}

}
