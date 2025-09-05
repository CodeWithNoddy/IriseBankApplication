package Overloading;

public class Calculator {
	
	public Calculator() {
		
		
	}
	public Calculator(int a) {
		
		
	}
	public Calculator(int a ,int b) {
		
		
	}
	
//	public static void printsomething(int a , int b) {
//		
//		
//		
//	}
//	
	
	
		public void addition(int a, int b) {
		int sum = a+b;
		System.out.println("Sum of two numbers :" +sum);
		
		
	}
		public void addition(int a, int b, int c) {
			int sum = a+b+c;
			System.out.println("Sum of two numbers :"+sum);
			
			
			
		}
//		public void printsomething(String name, int id) {
//			
//			
//		}
//		public void printsomething(int id , String name) {
//			
//		}

}
