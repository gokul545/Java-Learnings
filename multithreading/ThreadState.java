package multithreading;

public class ThreadState extends Thread{
	@Override
	public void run() {
		try {
			Thread.sleep(4000); //4s
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[] args) throws InterruptedException {
		ThreadState t1 = new ThreadState();
		System.out.println(t1.getState()); //NEW
		t1.start();
		System.out.println(t1.getState()); //RUNNABLE
		Thread.sleep(2000); //2s
		System.out.println(t1.getState()); //TIMED_WAITING
		Thread.sleep(3000);
		System.out.println(t1.getState());
		
	}
}

