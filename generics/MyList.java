package generics;

public class MyList <T>{
	T value;
	
	public void setValue(T val) {
		this.value = val;
	}
	
	public T getValue() {
		return value;
	}
}
