package QBStringforloop;

import java.util.Scanner;

public class Replace2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = "nakulpawar111";
		String s1 = "";
		
		 for (int i = 0; i < s.length(); i++) {
	            char ch = s.charAt(i);
	            if (Character.isDigit(ch)) {
	                s += "#";
	            } else {
	                s += ch;		
	                }
		}
		System.out.println(s1+"ch");
		
	}
	
}
