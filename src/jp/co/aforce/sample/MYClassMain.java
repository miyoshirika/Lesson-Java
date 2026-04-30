package jp.co.aforce.sample;

public class MYClassMain {
	public static void main(String[] args) {
		MyAnnotation a = MyClass.class.getAnnotation(MyAnnotation.class);

	        System.out.println(a.value());
	    
	}

}
