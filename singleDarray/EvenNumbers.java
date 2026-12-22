package singleDarray;

import java.util.Scanner;

public class EvenNumbers {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int num[] = new int[5];

		System.out.println("Enter 5 values: ");
		for (int i = 0; i < 5; i++) {
			num[i] = scan.nextInt();
		}

		for (int i = 0; i < 5; i++) {
			System.out.println(num[i]);
		}

	}
}
