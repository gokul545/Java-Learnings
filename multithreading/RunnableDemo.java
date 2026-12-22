package multithreading;

public class RunnableDemo  implements Runnable{

	@Override
	public void run() {
		for (int i = 0; i < 1000; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
	
	public static void main(String[] args) {
		RunnableDemo rd = new RunnableDemo();
		Thread t1 = new Thread(rd);
		
		t1.start();
		
		for (int i = 0; i < 1000; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
	
	
}
