package QBStringforloop;

import java.util.Scanner;

public class DigitinString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String s= "Iriseinstitute111";
		String str = sc.next();
		int Count = 0;
		for(int i=0; i<s.length();i++) {
			char ch = s.charAt(i);
			
			if(Character.isDigit(ch)) {
				Count++;
			}
			
			
		}
		
		
		System.out.println(Count);
	}

}
