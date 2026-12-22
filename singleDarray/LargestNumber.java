package singleDarray;

import java.util.Scanner;

public class LargestNumber {
	public static void main(String args[]) {
		int []a = {12,15,85,96,35,89,54};
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			if(a[i]>max) {
				max = a[i];
			}
		}
		
		System.out.println(max);
	}
}
