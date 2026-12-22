package exceptionhandling;

public class MyClass {
	public static void main(String[] args)  {
		try {
			InvalidAgeException1.ageValidate(17);
		} catch (InvalidAgeException1 e) {
			System.out.println(e);
		}
	}
}
