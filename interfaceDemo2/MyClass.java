package interfaceDemo2;

public class MyClass implements MyInterface,YourInterface{

	
	public void one() {
		
		
	}

	
	public void three() {
		
		
	}
	
	public void four() {
		
	}
	
	public static void myMethod() {
		System.out.println("This is from MyClass");
	}
	
	public static void main(String[] args) {
		MyClass mc = new MyClass();
//		mc.one();
		myMethod();
		MyClass.myMethod();
	}
	
	
	
}
