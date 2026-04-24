package jp.co.aforce.sample;

public class Student {
	String name;
	int[] score;
	
	public Student(String name,int[] score) {
		this.name = name;
		this.score = score;
	}
		public void showAverage() {
			
			int sum = 0;

			for (int scores : score) {
				sum += scores;
			}

			double average = (double) sum / score.length;

			
			System.out.println("名前" + name);
			System.out.println("平均点" + average);
		
		
	}

}
