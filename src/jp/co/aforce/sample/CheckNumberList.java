package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.List;

public class CheckNumberList {
	
	public static void main(String[] args) {
		
		int score = 234567;
		
		List<String> fruitsList = new ArrayList<String>();
		
			
		if(score >= 10) {
			fruitsList.add("large");	
		}else  {
			fruitsList.add("small");
		}
		
		
	System.out.println(fruitsList);
	}

}
