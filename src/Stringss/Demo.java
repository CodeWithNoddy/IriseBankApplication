package Stringss;

public class Demo {
	public static void main(String[] args) {
		
		String s = "INformation technology";
		
		System.out.println(s.length());
		System.out.println(s.charAt(0));
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase());
		char c = s.charAt(1);
		
		System.out.println(s.concat("india"));
		
		System.out.println(s.endsWith("e"));
		System.out.println(s.startsWith("INf"));
		int i = s.indexOf('c');
		System.out.println(i);
		
		System.out.println(s.contains("technology"));
		
		System.out.println(s.isEmpty());
		
	}

}
