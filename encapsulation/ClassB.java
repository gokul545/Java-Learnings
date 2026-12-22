package encapsulation;

public class ClassB extends ClassA{
	
	public static void main(String[] args) {
		ClassB b = new ClassB();
		b.setNum(125);
		System.out.println(b.getNum());
	}
}
