package twoDarray;

import java.util.Scanner;

public class Demo {
	public static void main(String[] args) {	
		int b[][] = new int[3][3];
		
		Scanner scan = new Scanner(System.in);
		
//		b[0][0] = 10;
//		b[0][1] = 20;
		
		System.out.println("Enter 9 values: ");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				b[i][j] = scan.nextInt();
			}
		}
		
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {	
				System.out.print(" "+b[i][j]);
			}
			System.out.println();
		}
		
//		System.out.println(b[2][0]);
	}
}
