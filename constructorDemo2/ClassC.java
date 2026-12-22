package constructorDemo2;

public class ClassC extends ClassB{
	int a,b,c;
	//user defined Constructor
	public ClassC(int a, int b, int c) {
		super(a,b);
		this.c = c;
		
	}
	
	
	
	public static void main(String[] args) {
		ClassC c = new ClassC(10,20,30);
	}
}
