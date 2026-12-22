package encapsDemo;

public class User extends Bank{
	
	public static void main(String[] args) {
		User user = new User();
		
		user.setBalance(3000000);
		
		user.deposit(250000);
		
		user.withdraw(1000000);
				
		System.out.println(user.getBalance());
		
		
	}
}
