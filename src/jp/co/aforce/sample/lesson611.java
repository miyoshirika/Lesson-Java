package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class lesson611 {

	public static void main(String[] args) {
		
		List <Integer>numberList = new ArrayList <Integer>();
		
		numberList.add(1);
		numberList.add(6);
		numberList.add(9);
		numberList.add(14);
		numberList.add(15);
		
		Collections.reverse(numberList);
		
		System.out.println(numberList);
	}
}
