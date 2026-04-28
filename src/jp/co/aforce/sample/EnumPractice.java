package jp.co.aforce.sample;

public class EnumPractice {
	public static void main(String[] args) {
		for(DayPractice day :DayPractice.values()) {
			System.out.println(day);
		}
	}

}
