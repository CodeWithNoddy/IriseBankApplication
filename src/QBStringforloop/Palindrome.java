package QBStringforloop;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		    System.out.println("Enter a String :");
		    String s = sc.nextLine();   
		    String s1= "";
		       
		       
		        for (int i = s.length()-1; i >=0 ; i--) {
		            char ch= s.charAt(i);
		            s1 = s1+ch;
		         }
		   
	        if (s.equals(s1)) {
	          System.out.println(s+" is Palindrome");
		  } else {
		      System.out.println(s+" is not Palindrome");
		 }
	}

}
