package objectSerialize;

import java.io.Serializable;

public class Student implements Serializable{
	private static final long serialVersionUID = 1L;
	
	int id;
	String name;
	double mark;
	transient String password;
	
	public Student(int id, String name, double mark, String password) {
        this.id = id;
        this.name = name;
        this.mark = mark;
        this.password = password;
    }
	
	public void display() {                           
		System.out.println("ID: "+id);
		System.out.println("Name: "+name);
		System.out.println("Mark: "+mark);
		System.out.println("Password: "+password);
	}
	
}
