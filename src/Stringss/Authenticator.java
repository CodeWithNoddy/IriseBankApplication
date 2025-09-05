package Stringss;

import java.util.Scanner;

public class Authenticator {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		

		
		String Username = "nakulPawar";
		String Userpassword = "pnakul25";
		
		System.out.println("Enter username :");
		String Username1 = sc.next();

		
		if(Username.equals(Username1)) {
			System.out.println("Enter your password : ");
			String Userpass = sc.next();	
			if(Userpassword.equals(Userpass)){
				System.out.println("Your account is login");
			}
			else {
				System.out.println("Invalid Userpassword");
			}
		}else {
			System.out.println("Invalid Username");
		}		
	
		
	}
}
