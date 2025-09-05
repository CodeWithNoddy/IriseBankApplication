package QBStringforloop;

import java.util.Scanner;

public class Vowels {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s =sc.next();
		String s1 = "Mathematician";
		
		for(int i=0; i<s1.length() ;i++) {
			char ch= s1.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch =='u') {
				System.out.println(s1.charAt(i));
				
			}			
		}			
	}

}
