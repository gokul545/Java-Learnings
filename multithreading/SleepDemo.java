package multithreading;

public class SleepDemo extends Thread{
	
	@Override
	public void run() {
		System.out.println("Thread 1 entered run method");
		try {
			Thread.sleep(5000); //5s
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Vannakam da!! by T1");
	}
	
	public static void main(String[] args) throws InterruptedException {
		SleepDemo t1 = new SleepDemo();
		t1.start();
		Thread.sleep(2000); //2s
		
		System.out.println("Hello all!");
		
	}
}
