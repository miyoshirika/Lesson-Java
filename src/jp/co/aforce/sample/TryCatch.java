package jp.co.aforce.sample;

import java.util.Scanner;

public class TryCatch {
	public static void main(String[] args) {
//問１		
//		Scanner scanner = new Scanner(System.in);
//		
//		System.out.println("整数を入力してください");
//		
//		String input = scanner.nextLine();
//		
//		try {
//			int number = Integer.parseInt(input);
//			System.out.println(number+"÷2="+(number/2));
//		}catch(NumberFormatException e) {
//			System.out.println("エラー");
//		}
		
		
//問２		
//		try {
//			int result = 10 / 0;
//			System.out.println("計算結果:"+result);
//			}catch(ArithmeticException e) {
//				System.out.println("例外が発生しました:"+e.getMessage());
//			}
//		System.out.println("プログラム終了");
		
//問３		
//		try {
//			String str =null;
//			System.out.println(str.length());
//		}catch(ArithmeticException e) {
//			System.out.println("ArithmeticExceptionが発生しました");
//		}catch(NullPointerException e) {
//			System.out.println("NullPointerExceptionが発生しました");
//		}catch(Exception e) {
//			System.out.println("Exceptionが発生しました");
//		}
		
		
//問４		
//		try {
//			System.out.println("tryブロック開始");
//			throw new RuntimeException("エラー発生");
//		}catch(Exception e) {
//			System.out.println("catch ブロック" + e.getMessage());
//		}finally {
//			System.out.println("finally ブロック");
//		}
//		System.out.println("プログラム終了");
		
		
//問５		
//		try {
//			 int num = 10;
//			 int sum = 0;
//			 
//			if(sum==0) {
//				throw new IllegalArgumentException("0で割ることはできません");
//			}
//			
//			int number = num / sum;
//			System.out.println(number);
//		}catch(IllegalArgumentException e) {
//			System.out.println("例外が発生しました:"+e.getMessage());
//		}
		
		
//問６	
//		try {
//			int[] nums = {1,2,3};
//		System.out.println(nums[3]);
//		}catch(ArrayIndexOutOfBoundsException e) {
//			System.out.println("配列の範囲外です"+e.getMessage());
//		}
		
		
//問７
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("整数を入力してください");
		
		String num = scanner.nextLine();
		
		
		try {
			int number = Integer.parseInt(num);
			int result = 10/number;
			System.out.println("10÷" + number + "=" + result);
		}catch(NumberFormatException e) {
			System.out.println("数値を入力してください:"+e.getMessage());
		}catch(ArithmeticException e) {
			System.out.println("0以外の数字を入力してください:"+e.getMessage());
		}
		
	}

}
