package jp.co.aforce.sample;

import java.util.Scanner;

public class LessonWhile {

	public static void main(String[] args) {
//---------------------------while文--------------------------
//問１		
//		int i = 1;
//		while(i<11) {
//			System.out.println(i);
//			i++;
//		}
		

		
//問２		
//		int i = 1;
//		int sum = 0;
//		while(i<=100) {
//			sum += i;
//			i++;
//		}
//		System.out.println(sum);
		
		
		
//問３
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		int num = 0;
			
		System.out.println("整数を入力してください");
		
		while (true) {
			num = sc.nextInt();  
			if (num == 0) {      
				break;
			}
			sum += num;
		}
		System.out.println(sum);
	        
	    }
	}
