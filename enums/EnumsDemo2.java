package enums;


enum Role{
	HR,MANAGER,EMPLOYEE
}

public class EnumsDemo2 {
	public static void main(String[] args) {
		Role role = Role.MANAGER; // HR or MANAGER or EMPLOYEE
		
		if(role == Role.HR) {
			System.out.println("HR logged in!!!");
		}else if(role == Role.MANAGER) {
			System.out.println("Manager logged in!!!");
		}else {
			System.out.println("Employee logged in!!!");
		}
	}
}
