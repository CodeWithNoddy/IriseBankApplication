package assignment9;

import java.util.Scanner;

public class Positivenegativez {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number :");
		int num = sc.nextInt();
		
		if (num > 0) {
            System.out.println("it is Positive");
        } else if (num < 0) {
            System.out.println("it is Negative");
        } else {
            System.out.println("its Zero");
        }
		
	}
}
