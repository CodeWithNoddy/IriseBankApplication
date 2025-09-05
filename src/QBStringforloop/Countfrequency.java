package QBStringforloop;

import java.util.Scanner;

public class Countfrequency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);		
		
		System.out.println("Enter character to count :");
		String name = sc.nextLine();
		
		for(int i = 0; i < name.length();i++) {
		char ch = name.charAt(i);
		int a = ch;
		System.out.print(ch + "=" +a+", ");
		}

	}

}
