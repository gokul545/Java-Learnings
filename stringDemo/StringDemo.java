package stringDemo;

public class StringDemo {
	public static void main(String[] args) {
		String name = "Kanishka";
		
		
		name = "Nivedha";
		name = "Dhinesh";
		//      0123456
		
//		String txt = "Hello";
		String txt = new String("Hello");
		
		String word = "Dhinesh";
	
		System.out.println(name.toLowerCase());
		System.out.println(name.substring(0, 4));
		System.out.println(name.substring(3));
		
		if(name.equals(word)) {
			System.out.println("yes");
		}else {
			System.out.println("no");
		}
		
		
		
		System.out.println(name.indexOf('i'));
	}
}
