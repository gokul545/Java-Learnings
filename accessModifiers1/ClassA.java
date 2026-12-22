package accessModifiers1;

public class ClassA {
	//Default
	void one() {
		
	}
	
	public void two() {
		
	}
	
	protected void three() {
		
	}
	
	private void four() {
		
	}
	
	public static void main(String[] args) {
		ClassA a = new ClassA();
		a.one(); //default
		a.two(); //public
		a.three(); //protected
		a.four(); //private
		
	}
	
	
}
