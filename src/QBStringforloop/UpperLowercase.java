package QBStringforloop;

import java.util.Scanner;

public class UpperLowercase {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = "GODLIKEnation";
		
		int UCount = 0;
		int lCount = 0;
		
		for(int i=0; i<s.length();i++) {
			char ch = s.charAt(i);
		
			if(Character.isUpperCase(ch)) {
				UCount++;
				
			}else{
				lCount++;
			}
			
		}
		System.out.println("Upper case Count : " +UCount);
		System.out.println("lower case Count : " +lCount);
		
	}

}
