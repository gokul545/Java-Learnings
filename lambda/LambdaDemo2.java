package lambda;

public class LambdaDemo2 {
	public static void main(String[] args) {
//		YourInterface yi = new YourInterface() {  //Anonymous Class
//
//			@Override
//			public void one() {
//
//			}
//		};
		
		//Lambda expression
//		YourInterface yi = ()->{
//			System.out.println("Hello");
//		};
		
//		YourInterface yi = ()->System.out.println("Hello");
		
//		yi.one();
		
//		YourInterface yi = (x,y)->System.out.println(x+y);
//		
//		yi.two(27, 30);
		
		YourInterface yi = (x,y)-> x+y;
		
		int value = yi.three(27, 50);
		
		System.out.println(value);
	}
}
