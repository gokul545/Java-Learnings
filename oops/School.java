package oops;

public class School {
	int rollNo;
	String name;
	int age;
	String schoolName;
	
	public School() {
		this.rollNo = 100;
		this.name = null;
		this.age = 0;
		this.schoolName = "Servite hr sec school";
		
	}
	
	public static void main(String[] args) {
		School niv = new School();
					   //Constructor call  niv.rollNo = 100
		
		niv.name = "Nivedha";
		niv.age = 16;
		
		School gok = new School();
		gok.rollNo = 102;
		gok.name="Gokul";
		gok.age = 17;
		
		System.out.println(niv.schoolName);
		System.out.println(gok.schoolName);
		
		System.out.println(niv.rollNo);
		System.out.println(gok.rollNo);
	}
}
