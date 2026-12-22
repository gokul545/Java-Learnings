package lambda;

public class LambdaDemo {
	public static void main(String[] args) {
//		MyInterface mi = new MyInterface() {
//			
//			public void one() {
//				System.out.println("Hello");
//			}
//		};

//		MyInterface mi = (a,b)->{
//			System.out.println("Hello guys");
//		};
		
		MyInterface mi = (a,b)-> a+b;
		
		System.out.println(mi.one(10,20));
		
		
	}
}
