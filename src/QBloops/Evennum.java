package QBloops;

import java.util.Scanner;

public class Evennum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("print even numbers from 1 to 50 ");
		int a = 2;
		
		do {
			System.out.println(a);
			a  += 2;
			}
		while(a <=50);
	}

}
