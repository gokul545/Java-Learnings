package extras;

public class ClassB extends ClassA {

	public void two() {
		System.out.println("From ClassB two method");
	}

	public static void main(String[] args) {
//		ClassB b = new ClassB();
//		b.one();
//		b.two();
		
		ClassA a = new ClassB();
		
		a.one(); // can access super class method
		a.two(); // can access subclass method only if it is overridden
		
	}
}
