package twoDarray;

import java.util.Scanner;

public class TicketBooking {
	public static void main(String[] args) {
		int seats[][] = new int[5][6];
		int row,seat;
		Scanner scan = new Scanner(System.in);
		int choice = 0;
		do {
			System.out.println("Choose your option:");
			System.out.println("1. Display Seats\r\n" + "2. Book a Ticket\r\n" + "3. Cancel a Ticket\r\n" + "4. Exit");
			choice = scan.nextInt();
			
			switch (choice) {
			case 1:
				for (int i = 0; i < 5; i++) {
					for (int j = 0; j < 6; j++) {
						System.out.print(seats[i][j]+" ");
					}
					System.out.println();
				}
				break;
				
			case 2:
				System.out.println("Enter the row: ");
				row = scan.nextInt()-1;
				System.out.println("Enter the seat: ");
				seat = scan.nextInt()-1;
				
				if(seats[row][seat]==0) {
					seats[row][seat] = 1;
					System.out.println("Ticket booked successful!!!");
				}else {
					System.out.println("This ticket already booked!!!");
				}
				break;
			case 3:
				System.out.println("Enter the row: ");
				row = scan.nextInt()-1;
				System.out.println("Enter the seat: ");
				seat = scan.nextInt()-1;
				
				if(seats[row][seat]==1) {
					seats[row][seat] = 0;
					System.out.println("Ticket successfully canceled!!!");
				}else {
					System.out.println("This ticket was not not booked to cancel");
				}
				break;
			default:
				System.out.println("Invalid Option!!");
			}

		} while (choice != 4);
	}
}
