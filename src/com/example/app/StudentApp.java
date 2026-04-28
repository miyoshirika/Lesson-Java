package com.example.app;

import com.example.model.Student;
import com.example.service.StudentService;

public class StudentApp {
	
	public static void main(String[] args) {
		
		Student student = new Student("川嶋美楓",18);
		
		StudentService service = new StudentService();
		
		service.print(student);
	}

}
