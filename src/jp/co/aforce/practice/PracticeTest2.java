package jp.co.aforce.practice;

public class PracticeTest2 {

	public static void main(String[] args) {
		
//問１	
		final double TAX = 1.1;
		
		System.out.println("消費税率は"+(TAX-1)*100+"％");
		
//問２		
		int x = 480;
		double price = x *  TAX;
		
		System.out.println("税込み"+(int)price+"円");
		
//問３		
		String name = "三好利佳";
		
		System.out.println(name);
		
//問４		
		String a = "この商品の値段は";
		String b = "円です。";
		
		System.out.println(a + (int)price + b);
		
		
	}
}
