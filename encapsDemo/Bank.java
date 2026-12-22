package encapsDemo;

public class Bank {
	private int balance = 250000;
	
	//setter
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	//getter
	public int getBalance() {
		return this.balance;
	}
	
	
	public void deposit(int amount) {
			          //250000+20000
		this.balance = balance+amount;
		//System.out.println(balance);
	}
	
	public void withdraw(int amount) {
		this.balance = balance-amount;
		//System.out.println(balance);
	}
}
