package practice;

public class Pracdemo {
	
	public int i = 30;
	public int g = 40;
	
	public void m1() {
		int  sum = i+g;
		System.out.println(sum);
		
	}
	public void m2() {
		int sub = i-g;
		System.out.println(sub);
		
	}
	public void m3() {
		int mult = i*g;
		System.out.println(mult);
		
	}
	public void m4() {
		int div = i%g;
		System.out.println(div);
		
	}
	public static void main(String[] args) {
		
		Pracdemo ig = new Pracdemo();
		ig.m1();
		ig.m2();
		ig.m3();
		ig.m4();
		
		
	}

}
