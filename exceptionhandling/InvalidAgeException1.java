package exceptionhandling;

public class InvalidAgeException1 extends Exception{
	
	public InvalidAgeException1(String message) {
		super(message);
	}
	
	public static void ageValidate(int age) throws InvalidAgeException1 {
		if(age<18) {
			throw new InvalidAgeException1("Age should be 18 or more");
		}
	}
	
	
}
