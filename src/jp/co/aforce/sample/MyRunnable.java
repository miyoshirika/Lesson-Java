package jp.co.aforce.sample;

public class MyRunnable implements Runnable {
	
		@Override
		public void run() {
			System.out.println("Hello from a thread!");
		}
		public class Example01 {
			public static void main(String[] args) {
				MyRunnable t1 = new MyRunnable();
				
				Thread thread = new Thread(t1);
				
				thread.start();
				
				
			}
		}
		

	
	

}
