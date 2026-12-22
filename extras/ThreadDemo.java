package extras;

public class ThreadDemo extends Thread {

	@Override
	public void run() {
		if (Thread.currentThread().getName().equals("T2")) {
			for (int i = 0; i < 1000; i++) {
				System.out.println(Thread.currentThread().getName()); // Thread-0
			}
		}

	}

	public static void main(String[] args) {
//		System.out.println(Thread.currentThread().getName());
		ThreadDemo t1 = new ThreadDemo();
		ThreadDemo t2 = new ThreadDemo();
//		System.out.println(t1.getName());

//		t1.run();
		t1.setName("T1");
		t2.setName("T2");
		t1.start();
		t2.start();

		for (int i = 0; i < 1000; i++) {
			System.out.println(Thread.currentThread().getName()); // Thread-0
		}
	}
}
