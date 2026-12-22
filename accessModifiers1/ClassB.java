package accessModifiers1;

public class ClassB extends ClassA{ 
	public static void main(String[] args) {
		ClassB b = new ClassB();
		
		b.one(); //default
		b.two(); //public
		b.three(); //protected
		b.four(); // private can not be accessed here
	}
}
