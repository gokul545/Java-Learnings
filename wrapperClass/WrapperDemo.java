package wrapperClass;

public class WrapperDemo {
	public static void main(String[] args) {
		int a = 10;
//		a = null;  not possible
		Integer b = 20;
		
//		b = null;  possible
//		System.out.println(a+b);
		
		System.out.println(b.toString() + 10);
		
		String value = "250";

        int number = Integer.parseInt(value); //250
        
        System.out.println(number+100);
	}
}
