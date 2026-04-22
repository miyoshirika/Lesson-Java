package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.List;

public class lesson621 {
	
	public static void main(String[] args) {
		
			List <Integer>numberList = new ArrayList <Integer>();
		
			numberList.add(1);
			numberList.add(6);
			numberList.add(9);
			numberList.add(14);
			numberList.add(15);
			
			if(numberList.contains(14)) {
			    System.out.println("含まれています");
	        } else {
	            System.out.println("含まれていません");
	        }
	}

}
