package QBStringforloop;

import java.util.Scanner;

public class Upperlower2nd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str= "NAKUl PAWAR";
		String s = "";
		
		for(int i=0;i<str.length();i++) {
			char ch= str.charAt(i);
			
			if(Character.isUpperCase(ch)) {
				s +=Character.toLowerCase(ch);
					
			}else {
				s +=Character.toUpperCase(ch);
			}
		}
		System.out.println(s);
	}

}
