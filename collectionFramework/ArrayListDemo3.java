package collectionFramework;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListDemo3 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		LinkedList<Integer> lklist = new LinkedList<Integer>();
		
		lklist.add(10);
		lklist.add(20);
		lklist.add(30);
		lklist.add(40);
		lklist.add(50);
		
		System.out.println(lklist);
		
		
	}
}
