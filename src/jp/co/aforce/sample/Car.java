package jp.co.aforce.sample;

public class Car {

	String model;
	int speed;
		
		public Car (String model,int speed) {
			this.model=model;
			this.speed=speed;
		}
		
		public void showCar() {
			System.out.println("車種："+model);
			System.out.println("速度："+speed);
			System.out.println("------------");
		}
}
