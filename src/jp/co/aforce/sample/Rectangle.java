package jp.co.aforce.sample;

public class Rectangle {

	int height;
	int width;
	
	public Rectangle(int height,int width) {
		this.height = height;
		this.width = width;
	}
	
	public void showRectangle() {
		int area = height + width;
		
		System.out.println("高さは:"+ height);
		System.out.println("幅は:"+ width);
		System.out.println("面積は:"+ area);
	}
}
