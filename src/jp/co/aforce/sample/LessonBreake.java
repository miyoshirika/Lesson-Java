package jp.co.aforce.sample;

public class LessonBreake {

	public static void main(String[] args) {
//----------------------------breake-------------------------------
//問１		
//		for (int i = 1; i <= 10; i++) {
//		    if (i == 5) {
//		        break;
//		    }
//		    System.out.println(i);
//		}
		
		
		
//問２		
//		int[] numbers = {0,1,2,3,4,5,6,7,8,9};
//		
//		for(int i:numbers) {
//			if(i == 7) {
//				break;
//			}
//			System.out.println(i);
//		}
		
		
		
//問３		
		int[][] array = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };

	        outer:  
	        for (int i = 0; i < array.length; i++) {
	            for (int j = 0; j < array[i].length; j++) {

	                if (array[i][j] == 5) {
	                    System.out.println("5 を見つけました！");
	                    break outer;  
	                }
	            }
	        }

	        
		
		
		
		
	}
}
