package jp.co.aforce.sample;

import java.util.Scanner;

public class LessonDoWhile {

	public static void main(String[] args) {
//----------------------do-while文-------------------------
//問１	
//		int i = 1;
//		do {
//			System.out.println(i);
//			i++;
//		}while(i<=10);

		
		
//問２		
//		int i = 1;
//		int sum= 0;
//		
//		do {
//			sum+= i;
//			i++;
//		}while(i<=100);
//		System.out.println(sum);
		

		
//問３		
		Scanner sc = new Scanner(System.in);
		
		int sum = 0;
		int num;
		
		System.out.println("整数を入力してください");
		
		do {
			num = sc.nextInt();
			sum += num;
		} while (num != 0);
		
		System.out.println(sum);
		
	}
}
