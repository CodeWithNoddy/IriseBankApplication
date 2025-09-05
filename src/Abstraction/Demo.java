package Abstraction;

import java.util.Scanner;

public class Demo {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Employee e;
	     System.out.println("Enter choice :");
	     System.out.println("1.Manager");
	     System.out.println("2.HR");
		    int choice= sc.nextInt();
		switch (choice) {
		case 1: {
			
			System.out.println("Enter Manager Salary: ");
			double salary=sc.nextDouble();
			e=new Manager(salary);
			e.printSalary();
			break;
		}
		case 2:{
			System.out.println("Enter HR Salary: ");
			double salary=sc.nextDouble();
			e=new HR(salary);
			e.printSalary();
			break;
			
		}
		default:
			System.out.println("Exit");
		}
		 		
	}

}
