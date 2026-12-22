package accessModifiers2;

import accessModifiers1.ClassA;

public class MyClass extends ClassA{
	public static void main(String[] args) {
		MyClass mc = new MyClass();
		
		mc.one(); // default can not be accessed here
		mc.two(); // public
		mc.three(); //protected
		mc.four(); // private can not be accessed here
	}
}
