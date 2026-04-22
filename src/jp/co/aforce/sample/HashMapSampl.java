package jp.co.aforce.sample;

import java.util.HashMap;
import java.util.Map;

public class HashMapSampl {
	
	public static void main(String[] args) {
		
		Map <String,Integer> nameMap = new HashMap<>();
		
		nameMap.put("Bob", 1);
		nameMap.put("Alics", 2);
		nameMap.put("John", 2);
		nameMap.put("Tom", 1);
		
		int value = nameMap.get("Tarou");
		
		System.out.println(value);
	}

}
