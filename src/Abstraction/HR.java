package Abstraction;

public class HR extends Employee {
	double salary;
	public HR(double salary) {
		this.salary=salary;
		
	}
	
	
	@Override
	public void printSalary() {
		double deduction = salary * 0.1;
		double updatedSalary=salary-deduction;
		
		System.out.println("HR  salary After deduction  is :"+updatedSalary);
	
	}

}
