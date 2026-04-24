package jp.co.aforce.sample;

public class Circle {
	
	double radius;
	
	public Circle(double radius) {
		this.radius = radius;
	}	
	
	
	public void showCircle() {
		
		double pi = 3.14;
		
		double area = pi * radius * radius;
		
		System.out.println("半径:"+radius);
		System.out.println("面積:"+area);
		
	}

}
