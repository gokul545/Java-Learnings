package extras;

import java.util.Scanner;

public class Atm {
	public static void main(String[] args) {
		final int PIN = 9798;
		long balance = 8000000;
		Scanner scan = new Scanner(System.in);
		int count = 0;
		do {
			System.out.println("Enter the PIN: ");
			int entered = scan.nextInt();
			
			if(PIN!=entered) {
				System.out.println("Invalid PIN Number ");
				count++;
			}
			
			if(PIN == entered) {
				System.out.println("1.check balance");
				System.out.println("2.deposit");
				System.out.println("3.withdraw");
				System.out.println("4.Exit");
				
				int choice = scan.nextInt();
				
				switch (choice) {
				case 1:
					System.out.println("Balance:"+balance);
					break;
                
				case 2:
					
					System.out.println("Enter amount to deposit:");
					int depamt = scan.nextInt();
					while(depamt%100!=0) {
						System.out.println("Enter proper deposit amount");
						break;
					}
					balance+=depamt;
					System.out.println("Balance:"+balance);
					break;
					
				case 3:
					
					System.out.println("Enter amount to withdraw:");
					
					int withamt = scan.nextInt();
					while(withamt%100!=0) {
						System.out.println("Enter proper withdraw amount");
						break;
					}
					balance-=withamt;
					System.out.println("Balance:"+balance);
					break;
					
				case 4:
					System.out.println("Exited");
					count=3;
					
					break;
					
				default:
					break;
				}
			}
			
		} while(count != 3);
		
	}
}
