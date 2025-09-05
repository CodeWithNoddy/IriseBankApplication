package practice;

import java.util.Scanner;

public class Username {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String name = "nakul";
		String lname = "pawar";
		int year = 1985;
		int length = name.length();
		String result="";
		result = result+lname.charAt(0);
		for (int i=0; i<name.length()-1; i++) {
			result=result+name.charAt(i);
			
			
		}
		int num = year%100;
		result = result+num;
		System.out.println(result);
	}

}
