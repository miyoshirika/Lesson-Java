package jp.co.aforce.sample;

public class NumberPractice {

	public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        int result1 = sum(5, 10);
        int result2 = sum(3, 7, 2);

        System.out.println("2つの整数の和: " + result1);
        System.out.println("3つの整数の和: " + result2);
    }
}
