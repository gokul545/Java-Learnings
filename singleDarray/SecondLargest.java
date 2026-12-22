package singleDarray;

//Find the second-largest number without sorting the array.
public class SecondLargest {
	public static void main(String[] args) {
		int a[] = { 10, 50, 30, 80, 60 };
		int max = a[0];
		int maxIndex = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
				maxIndex = i;
			}
		}
		
//		System.out.println(maxIndex);
		
		a[maxIndex] = 0;
		max = a[0];

		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
		}
		
		System.out.println(max);
	}
}
