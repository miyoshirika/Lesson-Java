package jp.co.aforce.sample;

public class Person {
		
	String name;
	int age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public void showInfo() {
		System.out.println("名前：" + name);
		System.out.println("年齢：" + age);
	}
	
}

