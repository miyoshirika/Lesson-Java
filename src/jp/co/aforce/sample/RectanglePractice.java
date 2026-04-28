package jp.co.aforce.sample;

public class RectanglePractice {
	
	int width;
	int height;
	
	RectanglePractice (int width,int height){
		this.width = width;
		this.height = height;
	}
	
	RectanglePractice(int width){
		this.width = width;
		this.height = width;
	}
	
	public void printInfo() {
		System.out.println("幅"+width +"高さ"+height );
	}

}
