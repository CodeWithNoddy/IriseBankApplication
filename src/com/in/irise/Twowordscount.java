package com.in.irise;

import java.util.Scanner;

public class Twowordscount {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter two words separated by space:");
        String input = scanner.nextLine();
        String[] words = input.trim().split("\\s+");
        
        
        String[] word = input.trim().split("\\d+");
        int wordCount = word.length;
        System.out.println("Word count: " + wordCount);

	}

}
