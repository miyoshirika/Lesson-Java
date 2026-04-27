package jp.co.aforce.sample;

public class PersonPractice {

	String name;
	int age;
	
	public PersonPractice(String name,int age) {
		this.name = name;
		this.age = age;
	}
	public void showPerson() {
		System.out.println("名前は"+ name);
		System.out.println("年齢は"+age);
	}
}
