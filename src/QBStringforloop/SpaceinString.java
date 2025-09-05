package QBStringforloop;

import java.util.Scanner;

public class SpaceinString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s= "Im the developer";
		int Space = 0;
		
		for(int i=0;i<s.length();i++){
			char ch = s.charAt(i);
			if(ch== ' '){
			Space++;
		}
		
	}System.out.println(Space);
	}
}
