package jp.co.aforce.sample;

public class Robot {

	String move;
	
	public Robot (String move) {
		this.move = move;
	}
	
	public void showRobot() {
		System.out.println("ロボットは"+move);
	}
}
