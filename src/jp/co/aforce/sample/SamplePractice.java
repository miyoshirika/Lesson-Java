package jp.co.aforce.sample;

public class SamplePractice {
	public static void main(String[] args) {

		
//問１		
		String methodName = new Object() {}.getClass().getEnclosingMethod().getName();
		
		System.out.println(methodName);
		
			
		
	}

}
