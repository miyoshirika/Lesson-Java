package jp.co.aforce.sample;

public class CarPractice {
	String model;
	String coler;
	
    public CarPractice() {
        this.model = "Unknown";
        this.coler = "Unknown";
    }

    public CarPractice(String model, String coler) {
        this.model = model;
        this.coler = coler;
    }
    

    public void showCar() {
        System.out.println(model);
        System.out.println(coler);
    }

}
