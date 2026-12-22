package filehandling;

import java.io.File;
import java.io.IOException;

public class FileDemo {
	public static void main(String[] args) throws IOException {
		File file = new File("C:\\Users\\ocean\\OneDrive\\Desktop\\Bhadresh eclipse\\JavaBuds\\src\\filehandling\\demo.txt");
		
			if(file.createNewFile()) {  
				System.out.println("File created!!");
			}else {
				System.out.println("File already exist");
			}
		 
		}
			
	}

