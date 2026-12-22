package abstraction;

public abstract class MyClass {
	
	int a; //Declaration
	
	public void one() { //method definition
		System.out.println("From one method in MyClass");
	}
	
	public abstract void two();  //method declaration
	
	public static void main(String[] args) {
		//MyClass mc = new MyClass();
	}
}
