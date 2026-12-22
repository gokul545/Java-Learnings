package objectSerialize;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerializeDemo {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\objectSerialize\\student.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);

		Student s = (Student) ois.readObject();
		
		s.display();
		
		fis.close();
		ois.close();

	}
}
