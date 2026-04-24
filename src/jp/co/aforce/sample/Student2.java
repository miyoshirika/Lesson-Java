package jp.co.aforce.sample;

public class Student2 {
	String name;
	int[] scores;
	
	
	public Student2(String name, int[] scores) {
		this.name = name;
		this.scores = scores;
	}

	public void showStudent2() {

		int sum = 0;

		for (int score : scores) {
			sum += score;
		}

		double avg = (double) sum / scores.length;

		System.out.println("名前：" + name);
		System.out.println("合計点：" + sum);
		System.out.println("平均点：" + avg);
		System.out.println("----------------");
	}
}
