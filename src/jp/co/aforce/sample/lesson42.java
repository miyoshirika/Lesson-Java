package jp.co.aforce.sample;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class lesson42 {

	public static void main(String[] args) {
		
		LocalDate today = LocalDate.now();
		LocalDate birthday = LocalDate.of(2027,02,17);
		
		long days = ChronoUnit.DAYS.between(today, birthday);
		
		System.out.println(days);
	}
}
