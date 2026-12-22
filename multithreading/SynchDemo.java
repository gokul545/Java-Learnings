package multithreading;

public class SynchDemo implements Runnable {

	@Override
	public synchronized void run() {
		if (Thread.currentThread().getName().equals("T1")) {
			for (int i = 0; i < 1000; i++) {
				System.out.println(Thread.currentThread().getName());
			}
		}else {
			System.out.println("T2 entered");
		}
	}

	public static void main(String[] args) {
		SynchDemo sd = new SynchDemo();
		Thread t1 = new Thread(sd);
		Thread t2 = new Thread(sd);

		t1.setName("T1");
		t2.setName("T2");

		t1.start();
		t2.start();
	}

}
