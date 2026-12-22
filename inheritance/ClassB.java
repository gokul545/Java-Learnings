package inheritance;

public class ClassB extends ClassA {
	
	public static void main(String[] args) {
		ClassB b = new ClassB();
		
		System.out.println(b.a);
		b.one();
		System.out.println(b.name);
		
		
	}
}
