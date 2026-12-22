package oops;

public class Students {
	//Instance variable
	int rollNo;
	String name;
	int age;
	
	//user defined constructor
	public Students(int rollNo, String name, int age) {
		this.rollNo = rollNo;   //this - current object
		this.name = name;
		this.age = age;
	}
	
	//default constructor
	public Students() {
		this.age = 20;
	}
	
	//Without parameter without return type
	//Wit parameter without return type
	//Without parameter with return type
	//With parameter with return type
	
	//Instance method
	public void displayDetail() {
		System.out.println("RollNo: "+this.rollNo);
		System.out.println("Name: "+this.name);
		System.out.println("Age: "+this.age);
	}

	
	public static void main(String[] args) {
//		Students varshini = new Students();
		Students varshini = new Students(24,"Jayavarshini",21);
		Students sadha = new Students(30,"Sadha",19);
//		System.out.println(varshini.rollNo);
//		System.out.println(varshini.name);
//		System.out.println(varshini.age);
//		System.out.println(sadha.rollNo);
//		System.out.println(sadha.name);
//		System.out.println(sadha.age);
		varshini.displayDetail();
		sadha.displayDetail();
		
	}
}
