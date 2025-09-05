package Abstraction;

public class Manager extends Employee{
	double salary;
	public Manager(double salary) {
		this.salary=salary;
		
	}
	
	@Override
	public void printSalary() {
		double deduction = salary * 0.1;
		double updatedSalary=salary-deduction;
		
		System.out.println("Manager  salrary After deduction  is :"+updatedSalary);
	}
	
	
	

}
