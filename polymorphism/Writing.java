package polymorphism;

public class Writing extends Exam{
	public void pen() {
		System.out.println("Writing using blue pen");
	}
	
	public static void main(String[] args) {
		Writing w = new Writing();
		w.pen();
	}
}
