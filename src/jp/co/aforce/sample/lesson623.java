package jp.co.aforce.sample;

import java.util.LinkedList;

public class lesson623 {

	 public static void main(String[] args) {

		 LinkedList<String> member = new LinkedList<String>();
		 
			member.add("kawashima");
			member.add("ebata");
			member.add("kudou");
			member.add("matunaga");
			
	        System.out.println(member.getFirst());
	        System.out.println(member.getLast());
	    }
}
