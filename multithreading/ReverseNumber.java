package multithreading;

public class ReverseNumber extends Thread {

    public void run() {

       System.out.println("Thread in run method");

       try {
           for (int i = 10; i >= 1; i--) {
               System.out.println(i);
               Thread.sleep(1000);
           }
       }
       catch (InterruptedException e) {
           e.printStackTrace();
       }

       System.out.println("Happy NewYear!!!");
       
   }


   public static void main(String[] args) {

	   ReverseNumber t = new ReverseNumber();
       t.start();
   }
}