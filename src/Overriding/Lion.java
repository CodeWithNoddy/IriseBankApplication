package Overriding;

public class Lion extends Animal{
	
	
	public Lion() {
		this(123);
	}
	public Lion(int a) {
		System.out.println("a in constuctor is :"+a);
	}
	
	public int number = 123;
	
	public void printColor() {
		System.out.println("Yellow black stripped");
	}
	
	public void something() {
		System.out.println("something method");
		System.out.println(this.number);
		this.printColor();
	}
	
	

	@Override
	public void printName() {
		// TODO Auto-generated method stub
		super.printName();
	}
	
	
	

}
