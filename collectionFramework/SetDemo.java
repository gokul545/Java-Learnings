package collectionFramework;

import java.util.ArrayList;
import java.util.HashSet;

public class SetDemo {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(10);
		list.add(20);
		list.add(30);

		System.out.println(list);

		HashSet<Integer> set1 = new HashSet<Integer>();
		HashSet<Integer> set2 = new HashSet<Integer>();
		set1.add(10);
		set1.add(20);
		set1.add(30);
		set1.add(40);
		set1.add(10);
		set1.add(20);
		set1.add(30);
		
		
		
		set2.add(10);
		set2.add(20);
		set2.add(70);

		System.out.println(set1);

//		System.out.println(set.remove(20));
		set1.removeAll(set2);  // set1 - set2 (Set differance)
		System.out.println(set1);
		
		set1.addAll(set2);    //set1 U set2 (Set union)
		System.out.println(set1);
		
		set1.retainAll(set2);  // set1 n set2 (Set intersection)
		
		System.out.println(set1);
	}
}
