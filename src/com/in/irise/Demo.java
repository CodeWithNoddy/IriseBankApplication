package com.in.irise;

import java.util.Scanner;

public class Demo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name :");
		String n= sc.next();
		
		System.out.println("welcome to bank :"+n);
		System.out.println("Enter your amount :");
		int amount = sc.nextInt();
		
		int balance = 10000;
		
		if(amount % 100 ==0 && amount>=100) {
			if(amount <= balance) {
				System.out.println("amount is approved :");
			}
			else {
				System.out.println("insufficient balance :");
			}
		}
			else {
				System.out.println("invalid amount :");
			}
		switch (balance) {
		case 1: {
			System.out.println("approved ");
			System.out.println("total amount :"+balance);
			break;
		}	
			case 2:
				System.out.println("rejected. insufficient balance :");
					break;
			case 3:{
				System.out.println("rejected :Enter amount in multiplies of 100 :");

			}
			default:
			System.out.println("invalid statement :");
		   }
		}
	}

