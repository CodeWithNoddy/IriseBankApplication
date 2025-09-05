package QBStringforloop;

import java.util.Scanner;

public class Consonant {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String str= sc.next();
		int Count=0;
		
		for(int i=0; i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch !='u') {
				Count++;
			}
			
		}
		System.out.println(Count);
	}

}
