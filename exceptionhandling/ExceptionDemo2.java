package exceptionhandling;

import java.util.Scanner;

public class ExceptionDemo2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		try {
		int a = scan.nextInt();
		}catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("Hello");
	}
}
