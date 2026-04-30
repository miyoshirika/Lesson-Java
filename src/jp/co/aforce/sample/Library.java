package jp.co.aforce.sample;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Library {
	public static void main(String[] args) {
		
		
		
//問１		
		LocalDate today = LocalDate.now();
		LocalDate nextweek = today.plusWeeks(1);
		
		System.out.println(nextweek);
	
	
//問２	
		int absValue = Math.abs(-10);
		System.out.println(absValue);
		
		
//問３		
		int[] numbers = {5,3,8,1};
		
		Arrays.sort(numbers);
		
		System.out.println(Arrays.toString(numbers));
		
		
//問４		
		LocalDateTime now = LocalDateTime.now();
		
		DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH時mm分");
		System.out.println(now.format(f));
	}	
}
