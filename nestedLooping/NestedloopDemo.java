package nestedLooping;

public class NestedloopDemo {
	public static void main(String[] args) {
		for (int i = 0; i < 5; i++) {
			System.out.println("i : "+i);  //0 1
			for (int j = 0; j < 5; j++) {
				System.out.println("j : "+j); //0 1 2 3 4
			}
		}
	}
}
