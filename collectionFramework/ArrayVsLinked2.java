package collectionFramework;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayVsLinked2 {
	public static void main(String[] args) {

        ArrayList<Integer> alist = new ArrayList<Integer>();
        LinkedList<Integer> llist = new LinkedList<Integer>();

        for (int i = 0; i < 10000; i++) {
            alist.add(i);
            llist.add(i);
        }

        long alStart = System.currentTimeMillis();

        for (int i = 0; i < 10000; i++) {
            alist.get(i);
        }

        long alEnd = System.currentTimeMillis();

        long llStart = System.currentTimeMillis();

        for (int i = 0; i < 10000; i++) {
            llist.get(i);
        }

        long llEnd = System.currentTimeMillis();

        System.out.println("Time taken by ArrayList: "
                + (alEnd - alStart) + " ms");

        System.out.println("Time taken by LinkedList: "
                + (llEnd - llStart) + " ms");
    }
}
