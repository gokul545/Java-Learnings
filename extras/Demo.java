package extras;

public class Demo {
	int a = 10;

	public void one() {
		System.out.println("From instance one method");
	}

	public void two() {
		one();
	}

	public static void three(Demo d) {
		d.one();
		four();
	}

	public static void four() {
		
	}

	public static void main(String[] args) {
		Demo d1 = new Demo();
		three(d1);

	}
}
