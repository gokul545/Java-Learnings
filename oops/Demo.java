package oops;

public class Demo {
	//Instance variable or Global variable
	int a;
	String s;
	int age;
	
	//Default Constructor
	public Demo() {
		this.a = 0;      //this - Current object
		this.s = null;
		this.age = 0;
	}


	
	public static void main(String[] args) {
		Demo d1 = new Demo();
		            //Constructor call
		int  x = 10;
		
		Demo d2 = new Demo();
		
		System.out.println(d1.a);
		System.out.println(d1.s);
		
		System.out.println(d2.a);
		System.out.println(d2.s);
		
	}
}
