package jp.co.aforce.sample;

import java.util.Scanner;

public class LessonIf {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner (System.in);
		
		System.out.println("年齢を入力してください");
		
		int age = scanner.nextInt();
		
		if(age<=12) {
			System.out.println("無料");
		}else if(age<60) {
			System.out.println("1000円");
		}else if(age>60) {
			System.out.println("500円");
		}
	}
	
}
