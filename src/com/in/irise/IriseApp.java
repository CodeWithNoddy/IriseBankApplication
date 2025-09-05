package com.in.irise;

import java.util.Scanner;

public class IriseApp {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name :");
		String name = sc.next();
		
		System.out.println("Heyy Welcome "+name);
		
		
		
		System.out.println("Enter your amount :");
		int amount = sc.nextInt();
		
		 if (amount>500) {
			 System.out.println("Your amount is credited");
		 }
		 else {
			 System.out.println("Invalid amount"); 
		 }

	}

}
