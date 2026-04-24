package jp.co.aforce.sample;

public class Student2Main {

	public static void main(String[] args) {

		int[] score1 = {80, 90, 70};
		int[] score2 = {60, 75, 85};
		int[] score3 = {67, 34, 19};
		int[] score4 = {96, 35, 81};
		
		
		Student2 student1 = new Student2("川嶋", score1);
		Student2 student2 = new Student2("江端", score2);
		Student2 student3 = new Student2("工藤", score3);
		Student2 student4 = new Student2("松永", score4);
		

		student1.showStudent2();
		student2.showStudent2();
		student3.showStudent2();
		student4.showStudent2();
	}
}
