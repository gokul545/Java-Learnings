package accessModifiers1;

public class ClassC {
	public static void main(String[] args) {
		ClassA a = new ClassA(); //Targeted object creation
		
		a.one(); //default
		a.two(); //public
		a.three(); //protected
		a.four(); //private can not be accessed here
	}
}
