package filehandling;

import java.io.FileReader;
import java.io.IOException;

public class FileReading {
	public static void main(String[] args) throws IOException {
		FileReader fr = new FileReader(
				"C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\filehandling\\demo.txt");

//		int a = 10;
//
//		double x = a; // Implicit type conversion
//
//		double y = 22.25;
//
//		int b = (int) y; // Explicit type conversion
//
//		System.out.println(b);
		
		int data;
		while ((data = fr.read()) != -1) {
			System.out.print((char) data);
		}

		fr.close();

	}
}
