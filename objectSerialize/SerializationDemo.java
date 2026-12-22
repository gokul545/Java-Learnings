package objectSerialize;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationDemo {
	public static void main(String[] args) throws IOException {
		Student s = new Student(101, "Pavithra", 97,"1234");
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\objectSerialize\\student.ser");
		
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(s);
		
		fos.close();
		oos.close();
		
	}
}
