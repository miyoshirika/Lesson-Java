package jp.co.aforce.sample;

public class LessonFor {

	public static void main(String[] args) {
//---------------------for文-----------------------------------
//問１
//		for(int i = 1;i<=10;i++){
//			System.out.println(i);
//		}
		

		
//問２
//		int sum = 0;
//		
//		for(int i=1; i<=100 ; i++) {
//			sum += i;
//		}
//		
//		System.out.println(sum);
		
		

//問３
		int a = 1;
		int b = 1;
		
		System.out.println(a);
		System.out.println(b);
		
		for(int i=3 ; i<=10 ; i++) {
			int c = a+b;
			
			System.out.println(c);
			a=b;
			b=c;
		}
		
		
		
	}
}
