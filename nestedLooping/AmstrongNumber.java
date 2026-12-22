package nestedLooping;

import java.util.Scanner;

public class AmstrongNumber {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		int num2 = num;
		int num3 = num;
		int digit = 0;
		
		int res = 0;
		while(num2!=0) {
			num2 = num2/10;
			digit++;
		}
		
		while(num3 != 0) {
			int rem = num3%10;
			int prod = 1;
			for (int i = 0; i < digit; i++) {
				prod*=rem;
			}
			num3 = num3/10;
			res+=prod;
		}
		System.out.println(res);
		if(num == res) {
			System.out.println("Amstrong Number");
		}else {
			System.out.println("Not an Amstrong Number");
		}
		
		
	}
}
