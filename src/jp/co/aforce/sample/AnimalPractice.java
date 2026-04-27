package jp.co.aforce.sample;

public class AnimalPractice {
	void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dogs extends AnimalPractice {
    @Override
    void makeSound() {
        System.out.println("ワンワン");
    }
}

class Cats extends AnimalPractice {
    @Override
    void makeSound() {
        System.out.println("ニャー");
    }
}

 class Main {
    public static void main(String[] args) {
    	AnimalPractice dog = new Dogs();
    	AnimalPractice cat = new Cats();

        dog.makeSound();
        cat.makeSound();
    }
	
}



