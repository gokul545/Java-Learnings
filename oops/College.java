package oops;

public class College {
	int id;
	String name;
	String dept;
	
	//User defined Constructor or Parameterized constructor
	public College(int id, String name, String dept) {
		this.id = id;
		this.name=name;
		this.dept=dept;
	}
	
	public static void main(String[] args) {
		College sadha = new College(101,"Sadha","CSE");
		System.out.println(sadha.name);
		System.out.println(sadha.dept);
		
	}
}
