package dummy;

public class School {
	//Instance variable
	int rollNo;
	String name;
	int age;
	
	public School(int rollNo, String name, int age) {
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
	}
	
	public School() {
		
	}
	
	public School(int rollNo, String name) {
		this.rollNo = rollNo;
		this.name = name;
		this.age = 18;
	}
	
	public void displayDetails() {
		System.out.println("RollNo: "+this.rollNo);
		System.out.println("Name: "+this.name);
		System.out.println("Age: "+this.age);
	}
	
	public static void main(String[] args) {
//		School kani = new School();
//		School pavi = new School();
//						//Constructor call
//		kani.rollNo = 57;
//		kani.name = "Kanishka";
//		kani.age = 18;
//		
//		pavi.rollNo = 72;
//		pavi.name = "Pavithra";
//		pavi.age = 17;
		
		School kani = new School(57,"Kanishka",18);
		School pavi = new School(72,"Pavithra",17);
		
		School goku = new School(35, "Gokul");
		
//		System.out.println(kani.name);
//		System.out.println(kani.rollNo);
//		System.out.println(kani.age);
		
		kani.displayDetails();
		pavi.displayDetails();
		goku.displayDetails();
		
		
	}
}
