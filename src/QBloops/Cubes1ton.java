package QBloops;

import java.util.Scanner;

public class Cubes1ton {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 int a = 1;
		 do {
				System.out.println(a * a * a);
				a++;
			} while (a <= n);
	}
}
