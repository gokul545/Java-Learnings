package multithreading;

public class SyncDemo2 implements Runnable{
	
	@Override
	public void run() {
		
		for (int i = 0; i < 1000; i++) {
			System.out.println("Concurrent by:" + Thread.currentThread().getName());
		}
		
		
		synchronized (this) {
			for (int i = 0; i < 1000; i++) {
				System.out.println(Thread.currentThread().getName());
			}
		}
		
	}
	
	
	public static void main(String[] args) {
		SyncDemo2 sd = new SyncDemo2();
		Thread t1 = new Thread(sd);
		Thread t2 = new Thread(sd);
		t1.setName("T1");
		t2.setName("T2");
		t1.start();
		t2.start();
	}

}
