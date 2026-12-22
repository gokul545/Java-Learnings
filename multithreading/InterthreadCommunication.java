package multithreading;

public class InterthreadCommunication implements Runnable {

	static int value = 0;

	@Override
	public void run() {
		synchronized (this) {

			if (Thread.currentThread().getName().equals("T1")) {

				System.out.println("Waiting...");

				try {
					wait();
				} catch (Exception e) {
				}

				System.out.println("Value: " + value + " "+Thread.currentThread().getName());

			} else {
				value = 10;
				System.out.println("Value set: " + value + " "+Thread.currentThread().getName());

				notify();
			}
		}

	}

	public static void main(String[] args) throws InterruptedException {
		InterthreadCommunication itc = new InterthreadCommunication();
		Thread t1 = new Thread(itc);
		Thread t2 = new Thread(itc);
		
		t1.setName("T1");
		t2.setName("T2");

		t1.start();
		t2.start();
	}

}
