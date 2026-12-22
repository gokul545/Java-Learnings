package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileWrinting {
	public static void main(String[] args) throws IOException {
		FileWriter fw = new FileWriter("C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\filehandling\\demo.txt",true);
		
		fw.write(" Pavithra");
		
		fw.close();
		
	}
}
