package filehandling;

import java.io.File;

public class FileDelete {
	public static void main(String[] args) {
		File file = new File("C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\filehandling\\demo.txt");		
		System.out.println(file.delete());
	}
}
