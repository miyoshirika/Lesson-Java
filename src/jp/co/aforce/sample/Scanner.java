package jp.co.aforce.sample;

public class Scanner {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
//-----------------------------if----------------------------------
//問１
//		int score =2344;
//		
//		
//		if(score%2 == 0) {
//			System.out.println("偶数");
//		}else {
//			System.out.println("奇数");
//		}
	
		
//問２		
//		int score = -4332;
//		
//		if(score>= 0) {
//			System.out.println("正の数");
//		}else  {
//			System.out.println("負の数");
//		}
		
		
//問３
//		int a = 12;
//		int b = 24;
//		int c = 4;
//		
//		if(a+b>c && b+c>a && c+a>b ) {
//			System.out.println("三角の辺の長さとして有効");
//		}else {
//			System.out.println("三角の辺の長さとして無効");
//		}
		
		
//--------------------------------switch---------------------------------		
//問３		
//		int week = 6;
//		String message;
//		
//		switch (week) {
//		case 1:
//			message = "月";
//			break;
//		case 2:
//			message = "火";
//			break;
//		case 3:
//			message = "水";
//			break;
//		case 4:
//			message = "木";
//			break;
//		case 5:
//			message = "金";
//			break;
//		case 6:
//			message = "土";
//			break;
//		case 7:
//			message = "日";
//			break;
//		default:
//			message = "不正な入力";
//	}
//		System.out.println(message);
		
		

//問４
//		int month = 6;
//		String message;
//		
//		switch (month) {
//		case 1:
//			message = "一月";
//			break;
//		case 2:
//			message = "二月";
//			break;
//		case 3:
//			message = "三月";
//			break;
//		case 4:
//			message = "四月";
//			break;
//		case 5:
//			message = "五月";
//			break;
//		case 6:
//			message = "六月";
//			break;
//		case 7:
//			message = "七月";
//			break;
//		case 8:
//			message = "八月";
//			break;
//		case 9:
//			message = "九月";
//			break;
//		case 10:
//			message = "十月";
//			break;
//		case 11:
//			message = "十一月";
//			break;
//		case 12:
//			message = "十二月";
//			break;
//		default:
//			message = "不正な入力";
//	}
//		System.out.println(message);
		
		
//問５		
		String score = "A";
		String message;
		
		switch (score) {
		case "A":
			message = "大変よくできました。";
			break;
		case "B":
			message = "よくできました。";
			break;
		case "C":
			message = "合格です。";
			break;
		case "D":
			message = "もう少し頑張りましょう。";
			break;
		case "F":
			message = "頑張りましょう。";
			break;

		default:
			message = "不正な入力";
	}
		System.out.println(message);
		
	}
}
