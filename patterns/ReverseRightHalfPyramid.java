package patterns;

public class ReverseRightHalfPyramid {
	public static void main(String[] args) {
		for (int i = 0; i < 5; i++) {
			for (int j = 5; j > i; j--) {
			//j = 54321  i = 0
			//j = 5432  i = 1
			//j = 543  i = 2
			//j = 54  i = 3
			//j = 5  i = 4
				
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}
