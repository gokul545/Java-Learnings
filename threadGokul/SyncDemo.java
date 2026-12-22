package threadGokul;

public class SyncDemo implements Runnable {
//	@Override
//	public synchronized void run() {
//		for (int i = 0; i < 200; i++) {
//			System.out.println(Thread.currentThread().getName());
//		}
//		
//	}

//	@Override
//	public void run() {		
//		synchronized (this) { // Synchronized block
//			for (int i = 0; i < 200; i++) {
//				System.out.println(Thread.currentThread().getName());
//			}
//		}
//
//	}
	
	@Override
	public  void run() {	
		one();
	}
	
	public synchronized void one() {
		for (int i = 0; i < 200; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}

	public static void main(String[] args) {
		SyncDemo sd = new SyncDemo();
		Thread t1 = new Thread(sd);
		Thread t2 = new Thread(sd);
		Thread t3 = new Thread(sd);
		Thread t4 = new Thread(sd);
		t1.setName("T1");
		t2.setName("T2");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}
}
