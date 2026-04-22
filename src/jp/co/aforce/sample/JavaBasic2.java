package jp.co.aforce.sample;

import java.util.HashMap;
import java.util.Map;

public class JavaBasic2 {
	
	public static void main(String[] args) {
		
		Map <String,Integer> valueMap = new HashMap<>();
		
		valueMap.put("りんご",100);
		valueMap.put("みかん",80);
		valueMap.put("バナナ",120);
		valueMap.put("いちご",300);
		
		String fruits = "いちご";
		
		if(valueMap.containsKey(fruits)) {
			System.out.println(valueMap.get(fruits) + "円");
		}else{
				System.out.println("申し訳ありませんが、その商品は取り扱っておりません。");
		}
	}
	
}

