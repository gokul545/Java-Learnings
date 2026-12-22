package collectionFramework;

import java.util.LinkedHashSet;

public class SetDemo2 {
	public static void main(String[] args) {
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		set.add(10);
		set.add(20);
		set.add(30);		
		
		System.out.println(set);
		
		System.out.println(set.getFirst());
		System.out.println(set.getLast());
	}
}
