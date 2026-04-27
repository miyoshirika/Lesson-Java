package jp.co.aforce.practice;

import java.util.ArrayList;
import java.util.List;

public class PracticeTest3 {
	
	public static void main(String[] args) {
//問１		
		String[] stationery = {"シャープペンシル","ボールペン","リングノート","クリップ","消しゴム"};
//問２		
		System.out.println(stationery[1]);
		
//問３		
		List<String> nameList = new ArrayList<String>();
		
		nameList.add("山田太郎");
		nameList.add("鈴木花子");
		nameList.add("佐藤二郎");
		nameList.add("山田太郎");
		nameList.add("高橋三郎");
		
//問４	
		String element0 = nameList.get(2);
		System.out.println(element0);
	
	
	}
}
