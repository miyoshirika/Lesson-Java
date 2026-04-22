package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class lesson612 {

	public static void main(String[] args) {
		
		List <Integer>numberList = new ArrayList <Integer>();
		
		numberList.add(1);
		numberList.add(6);
		numberList.add(9);
		numberList.add(14);
		numberList.add(15);
		
		HashSet<Integer> set = new HashSet<>(numberList);
		
		System.out.println(set);
	}
}
