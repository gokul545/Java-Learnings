package accessModifiers2;

import accessModifiers1.ClassA;

public class YourClass {
	public static void main(String[] args) {
		ClassA a = new ClassA();
		
		a.one();// default can not be accessed here
		a.two();// public
		a.three();// protected can not be accessed here
		a.four(); // private can not be accessed here
	}
}
