package constructorClass;

public class ClassC extends ClassB{
	public ClassC() {
		super();
		System.out.println("Sera");
	}
	

	
	public static void main(String[] args) {
		ClassC c = new ClassC();
		
	}
}
