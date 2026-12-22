package multithreading;

public class Demo extends Thread{
	
	@Override
	public void run() {
		for (int i = 0; i < 1000; i++) {
			System.out.println(Thread.currentThread().getName());
		}
		
	}
	
	public static void main(String[] args) { //Main Thread
		Demo t1 = new Demo(); // thread created
		
//		System.out.println(Thread.currentThread().getName());
		
//		t1.run(); should not call this
		t1.setName("T1");
		t1.start();
		
		for (int i = 0; i < 1000; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
	
	
	
}
