package collectionFramework;

import java.util.ArrayList;

public class ArrayListDemo2 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(10);  //0
//		list.add("Hello");
//		list.add(10.25);
		list.add(20);//1
		list.add(30);//2
		list.add(40);//3
		list.add(60);//4
		
		list.add(4,50);
		//list.set(4,50); // replace
		
		list.remove(5);
		
		
		
		System.out.println(list);
//		System.out.println(list.get(0));
		
		
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		
	}
}
