package jp.co.aforce.sample;

public class CounterPractice {
	
	int count = 0;
	
	public synchronized void increment() {
		count++;
	}
	int getCount() {
		return count;
	}

}
