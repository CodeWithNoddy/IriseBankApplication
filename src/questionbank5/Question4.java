package questionbank5;

import java.util.Scanner;

public class Question4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String :");
		
		String s = "Hello World";
		String s1 = sc.next();
		System.out.println(s.equalsIgnoreCase(s));
		
	}

}
