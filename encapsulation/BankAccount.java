package encapsulation;

public class BankAccount {
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	
	public void setaccountNumber(int accountNumber ) {
		this.accountNumber=accountNumber;
	}
	public void setaccountHolderName(String aaccountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public void setbalance(double balance) {
		this.balance=balance;
	}
	
	public int getaccountNumber() {
		return accountNumber;
	}
	public String getaccountHolderName() {
		return accountHolderName;
	}
	public double getbalance() {
		return balance;
	}
	public void deposit(double amount ) {
		
		
	}
	public void withdraw(double amount) {
		if(balance < amount);
		
	}

}
