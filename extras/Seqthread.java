package extras;

import java.util.Iterator;

public class Seqthread extends Thread {
    public static void main(String[] args) {
    	System.out.println(Thread.currentThread().getName());
    	
		System.out.println("Hello");
		
		for (int i = 0; i < 3; i++) {
			System.out.println(i);
		}
	}
}
