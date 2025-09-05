package com.in.irise;

import java.util.Scanner;

public class Fancontrol {
	public static void main(String[] args) {
		Scanner sc = new  Scanner(System.in);
		System.out.println("Enter number between(0,1,2,3)");
		int speed;
		do {
		speed= sc.nextInt();
		
		switch(speed) {
		case 0:
			System.out.println("Your fan is off");
			break;
			
		case 1:
			System.out.println("Your fan is on low speed");
			break;
			
		case 2:
			System.out.println("Your fan is on medium speed");
				break;
				
		case 3:
			System.out.println("Your fan is on high speed");
				break;
				
			default:
				System.out.println("Invalid number fan stop.....");
		}
	
	}while(speed!=4);
}
}
