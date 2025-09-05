package QBStringforloop;

import java.util.Scanner;

public class Reversestring {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String s =sc.nextLine();
		String reverse ="";
		
		for(int i=s.length()-1;i>=0; i--) {
			char ch = s.charAt(i);
				reverse=reverse+ch;
			
		}
		System.out.println(reverse);

	}

}
