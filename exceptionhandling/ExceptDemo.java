package exceptionhandling;

import java.util.Scanner;

public class ExceptDemo {
	public static void main(String[] args) {
		int a = 10;
		int b = 0;
//		
//		try {
//		System.out.println(a / b);
//		}catch(ArithmeticException e) {
//			System.out.println(e.getMessage());
//		}
//		
//		System.out.println("Hello world");
//		
//		
//		String s = "Nivedha";
//		
//		try {
//		System.out.println(s.charAt(10));
//		}catch(StringIndexOutOfBoundsException e) {
//			System.out.println(e.getMessage());
//		}
//		
//		System.out.println(s);
		
		Scanner s = new Scanner(System.in);
		
		
		try {
		System.out.println(a / b);
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}finally {
			s.close();
			System.out.println("This will always work");
		}
		
	}
}
