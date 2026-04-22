package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.Collections;

public class lesson622 {
	
	public static void main(String[] args) {

        ArrayList<String> member = new ArrayList<String>();

        member.add("kawashima");
        member.add("ebata");
        member.add("kudou");
        member.add("matunaga");

        Collections.sort(member);

            System.out.println(member);
	}
}

