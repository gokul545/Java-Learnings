package looping;

import java.util.Scanner;

public class GetInput {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num;
		int sum = 0;
		do {
			num = scan.nextInt();
						//		0 + 10
			sum+=num;  //sum = sum+num
		}while(num!=0);
		
		System.out.println("The sum of numbers you entered is: "+ sum);
	}
}
