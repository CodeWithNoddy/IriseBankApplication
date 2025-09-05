package QBloops;

import java.util.Scanner;

public class Num1ton {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter a number (n): ");
	        int n = sc.nextInt();

	        System.out.println(n);
	        for (int i = 1; i <= n; i++) {
	            System.out.println( i * i);
	        }
	}
}
