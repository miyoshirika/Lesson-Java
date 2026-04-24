package jp.co.aforce.sample;

public class LessonObject {

	public static void main(String[] args) {

		
//--------------------------カプセル化------------------------
//問２
//		 class Person {
//			private String name;
//			private int age;
//			
//			
//			public Person (String name) {
//				this.name = name;
//			}
//			public Person (int age) {
//				this.age = age;
//			}
//			
//			
//			public String getname () {
//				return name;
//			}
//			public int getage () {
//				return age;
//			}
//			
//			
//			public void setName (String name) {
//				this.name = name;
//			}
//			public void setAge (int age) {
//				this.age = age;
//			}
//		}
		 
		 
		 
//-----------------------------拡張----------------------------
//問２
//		 class Person {
//			 String name;
//			 int age;
//		 }
//		 
//		 class Student extends Person{
//			 String studentId;
//		 }
		 
		 
		 
//---------------------ポリモーフィズム-----------------------------------
//問２		 
		 class Animal{
			 void makeSound() {
				 System.out.println("Some sound...");
			 }
		 }
		 
		 class Dog extends Animal{
			 @Override
			 void makeSound() {
				 System.out.println("わんわん！");
			 }
		 }
		 class Cat extends Animal{
			 @Override
			 void makeSound() {
				 System.out.println("にゃんにゃん！");
			 }
		 }
	}
}
