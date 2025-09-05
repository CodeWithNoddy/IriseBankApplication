package QBStringforloop;

import java.util.Scanner;

public class Removespace {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str ="im the developer";
		String nspace="";
		
		for(int i=0; i<str.length();i++) {
			if(str.charAt(i)!=' ') {
				nspace +=str.charAt(i);
				
			}
			
		}
		System.out.println(nspace);
	}

}
