package collectionFramework;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<Integer>();
		
		queue.add(10);
		queue.add(20);
		queue.add(30);
		queue.add(40);
		//queue.get()
//		queue.remove();		
		int a = queue.poll();
		int b = queue.poll();	
		
		System.out.println(queue.element());
		System.out.println(queue.peek());
		
		System.out.println(queue.size());
		
		System.out.println(queue.isEmpty());
		System.out.println(queue);	
		
		System.out.println(a);
		System.out.println(b);	
	}
}
