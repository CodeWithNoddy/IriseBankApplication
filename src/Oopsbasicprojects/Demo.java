package Oopsbasicprojects;

import java.util.Scanner;

public class Demo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Calculator c;

		System.out.println("Enter your choice :");
		System.out.println("1.Addition :");
		System.out.println("2.substraction :");
		System.out.println("3.multiplication :");
		int choice = sc.nextInt();
		sc.nextLine();
//
//		System.out.println("Enter number between 1 to 5 :");
//		int n = sc.nextInt();

		switch (choice) {

		case 1: {
			c = new CalAddition();
			System.out.println("Addition between 1 to 3 Numbers : ");

			
			String str1 = sc.nextLine();
			String[] arr1 = str1.trim().split(" ");

			int[] temp = new int[arr1.length];
			for (int i = 0; i < arr1.length; i++) {
				temp[i] = Integer.parseInt(arr1[i].trim());
			}
			if (choice == 2) {
				System.out.println("Addition of (2 Numbers): " + c.addition(temp[0], temp[1]));
			} else if (choice == 3) {
				System.out.println(
						"Addition of (3 Numbers): " + ((CalAddition) c).add3(temp[0], temp[1], temp[2]));
			} else if (choice == 4) {
				System.out.println("Addition of (4 Numbers): "
						+ ((CalAddition) c).add4(temp[0], temp[1], temp[2], temp[3]));
			} else if (choice == 5) {
				System.out.println("Addition of (5 Numbers): "
						+ ((CalAddition) c).add5(temp[0], temp[1], temp[2], temp[3], temp[4]));
			} else {
				System.out.println("Invalid number of inputs! Please choose between 2 and 5.");
			}
			break;
		}
		}

	}

}
