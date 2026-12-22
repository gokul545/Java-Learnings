package collectionFramework;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayVsLinked {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		LinkedList<Integer> lklist = new LinkedList<Integer>();
		
		list.add(10);
		lklist.add(10);
		
		long alistStart = System.currentTimeMillis(); //5
		for (int i = 0; i < 9999; i++) {
			list.add(0,i);
		}
		long alistEnd = System.currentTimeMillis();//7
		
		
		long llistStart = System.currentTimeMillis();
		for (int i = 0; i < 9999; i++) {
			lklist.add(0,i);
		}
		long llistEnd = System.currentTimeMillis();
		
		System.out.println("Time taken by ArrayList: "+ (alistEnd - alistStart ));
		System.out.println("Time taken by LinkedList: "+ (llistEnd - llistStart ));
		
	}
}
