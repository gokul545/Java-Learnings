package polymorphism;

public class MyClass {
	
	//Method Overloading:
	public void sum() {
		int a = 12;
		int b = 17;
		System.out.println(a+b);
	}
	
	public void sum(int a) {
		int b = 20;
		System.out.println(a+b);
	}
	
	public void sum(int a, int b) {
		System.out.println(a+b);
		System.out.println("first");
	}
	
	public void sum(double a, int b) {
		System.out.println(a+b);
		System.out.println("Second");
	}
	
	
	
	public static void main(String[] args) {
		MyClass mc = new MyClass();  // Instance
		mc.sum();
		mc.sum(22);
		mc.sum(22,55);
		mc.sum(22.25,55);
	}
}
