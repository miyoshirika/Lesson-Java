package jp.co.aforce.practice;

public class PracticeTest5 {
	public static void main(String[] args) {
//問１		
		int r = new java.util.Random().nextInt(10);
			
		int fortune = r;
		String message;
		
		switch(fortune) {
			case 1:
				message="吉です";
				break;
			case 2:
				message="中吉です";
				break;
			case 3:
				message="大吉です";
				break;
			default:
				message= "凶です";
		}
		System.out.println(r);
		System.out.println(message);
		
		
//問２	
		int numbers = {numbers<100||};
		
		for(int n :numbers) {
			System.out.println(n);
		}
	}
}
