package iostream;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

public class IoDemo {
	public static void main(String[] args) throws IOException {
		
	
	FileInputStream fr = new FileInputStream(
			"C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\filehandling\\myTxt.txt");

	int data;
	while((data=fr.read())!=-1)
	{
		System.out.print((char) data);
	}

	fr.close();
	}
}
