package questionbank5;

import java.util.Scanner;

public class Question1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter string :");
		String input = sc.next();
		
		int length = input.length();
		System.out.println("The string is :"+length);
	}

}
