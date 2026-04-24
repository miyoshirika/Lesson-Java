package jp.co.aforce.sample;

public class Employee {
	int id ;
	String name ;
	double salary ;
	
	public Employee(int id,String name,double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}	
	
	public void raiseSalary(double percent) {
		salary = salary + salary * percent/100;
	}
	
	public void showEmployee() {
		System.out.println("ID:"+id);
		System.out.println("名前"+name);
		System.out.println("給料"+salary);
		
	}

}
