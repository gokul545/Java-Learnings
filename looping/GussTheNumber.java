package looping;

import java.util.Scanner;

public class GussTheNumber {
	public static void main(String[] args) {
		int secretNo = 47;
		
		Scanner scan = new Scanner(System.in);
		int userInput;
		do {
			System.out.println("Guss the number: ");
			userInput = scan.nextInt();//17
			if(userInput < secretNo) {
				System.out.println("Try higher!!");
			}else if(userInput > secretNo){
				System.out.println("Try Lower");
			}else {
				System.out.println("Congradulations you foun it!!");
			}
		}while(secretNo != userInput);
		
	}
}
