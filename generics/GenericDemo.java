package generics;

import java.util.ArrayList;

public class GenericDemo{
	public static void main(String[] args) {
//		ArrayList<Students> list = new ArrayList<Students>();
//		
//		list.add(new Students(1,"Gokul","IT"));
//		list.add(new Students(2,"Nivedha","CSE"));
//		list.add(new Students(3,"Sadha","AIML"));
//		
//		System.out.println(list);
//		System.out.println(list.get(0).getName());
		
//		ArrayList list = new ArrayList();
//		
//		list.add(10);
//		list.add(21.25);
//		list.add("Hello");
//		list.add(true);
//		
//		System.out.println(list);
		
		MyList<String> list = new MyList<String>();
		
		list.setValue("Sadha");
		list.setValue("Nivedha");
		System.out.println(list.getValue());
	}
}
