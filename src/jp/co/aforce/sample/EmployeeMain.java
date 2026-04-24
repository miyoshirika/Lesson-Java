package jp.co.aforce.sample;

public class EmployeeMain {

	public static void main(String[] args) {
		
		Employee employee1 = new Employee(13,"みふ",56432);
		
		employee1.raiseSalary(10);
		
		employee1.showEmployee();
	}
}
