package jp.co.aforce.practice;

public class PracticeTest4 {
	public static void main(String[] args) {
//問１		
//		List<String> animalList = new ArrayList<String>();
//		
//		animalList.add("犬");
//		animalList.add("猫");
//		animalList.add("うさぎ");
//		animalList.add("へび");
//問２		
//		String animal = "うさぎ";
//		
//		if(animalList.contains(animal)) {
//			System.out.println(animal+"は含まれています。");
//		}else {
//			System.out.println(animal+"は含まれていません。");
//		}
//問３		
		int month = 3;
		
		String message;
		
		switch(month) {
			case 1:
				message= "冬物セール";
				break;
			case 2:
				message= "春物を売る";
				break;
			case 3:
				message= "春物を売る";
				break;
			case 4:
				message= "春物を売る";
				break;
			case 5:
				message= "春物セール";
				break;
			case 6:
				message= "夏物を売る";
				break;
			case 7:
				message= "夏物を売る";
				break;
			case 8:
				message= "夏物セール";
				break;
			case 9:
				message= "秋物を売る";
				break;
			case 10:
				message= "冬物を売る";
				break;
			case 11:
				message= "冬物を売る";
				break;
			case 12:
				message= "冬物を売る";
				break;
			default:
				message= "不正な月です";
		}
		System.out.println(message);

	}
}
