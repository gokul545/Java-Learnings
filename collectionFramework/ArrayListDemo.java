package collectionFramework;

import java.util.ArrayList;

public class ArrayListDemo {
	
	
	public static void main(String[] args) {
//		int a[] = new int[5];
//						
//		for (int i = 0; i < 5; i++) {
//			a[i] = i;
//		}
//		
//		for (int i = 0; i < 5; i++) {
//			System.out.println(a[i]);
//		}
				 //Generic
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		list.set(2, 25);  //replace
		list.add(3, 30);  //append
		
		System.out.println(list);
		
		
	}
}
