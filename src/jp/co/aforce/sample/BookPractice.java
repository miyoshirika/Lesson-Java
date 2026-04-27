package jp.co.aforce.sample;

public class BookPractice {

	String title ;
	String author;
	int value;
	
	public BookPractice(String title,String author,int value) {
		this.title = title;
		this.author = author;
		this.value = value;;;
		
	}
	public BookPractice(String title,String author) {
		this.title = title;
		this.author = author;
	}
	
	public void showBook() {
		System.out.println(title);
		System.out.println(author);
		System.out.println(value);
		
	}
}
