package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.List;

public class ArrayListSampl {

	public static void main(String[] args) {
		
		List<Integer> numberList = new ArrayList <>();
		
		numberList.add(1);
		numberList.add(2);
		numberList.add(3);
		numberList.add(4);		
		
//		Integer element0 = numberList.get(1);
		
		numberList.add(5);
		numberList.add(6);
		
		numberList.remove(3);		
		numberList.remove(2);
		numberList.add(1,3);
		

		numberList.set(2,4);
		
		numberList.clear();
		
		System.out.println(numberList);
	}
}
