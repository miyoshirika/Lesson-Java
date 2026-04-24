package jp.co.aforce.sample;

public class CarMain {

	public static void main(String[] args) {
		Car car1 = new Car("ラパン",100);
		Car car2 = new Car("プラド",120);
		Car car3 = new Car("テスラ",200);
		Car car4 = new Car("パラゴン",300);
		
		car1.showCar();
		car2.showCar();
		car3.showCar();
		car4.showCar();
	}
}
