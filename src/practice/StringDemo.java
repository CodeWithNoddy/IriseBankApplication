package practice;

public class StringDemo {
		public static void main(String[] args) {
			String day = "Monday";
			int lengh = day.length();
			
			for(int i=0; i< day.length()-2; i++) {
				char c = day.charAt(i);
				System.out.println(day.charAt(i));
				
			}
		}
}
