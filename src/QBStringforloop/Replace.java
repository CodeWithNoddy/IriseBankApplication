package QBStringforloop;

import java.util.Scanner;

public class Replace {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str= "im the developer";
		String replace= "";
		
		for(int i=0; i<str.length();i++) {
			char ch=str.charAt(i);
				if(ch =='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				replace += '*';
		}else {
			replace += ch;
			}
		}
		System.out.println(replace);
	}

}
