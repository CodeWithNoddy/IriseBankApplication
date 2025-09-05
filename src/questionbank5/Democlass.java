package questionbank5;

public class Democlass {
	public static void main(String[] args) {
		
		String s ="irise";
		System.out.println(System.identityHashCode(s));
		
		s =s.toLowerCase();
		System.out.println(System.identityHashCode(s));
		
		s = s.toUpperCase();
		System.out.println(System.identityHashCode(s));
		
		System.out.println(s);
		
		
	}

}
