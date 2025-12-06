package practicebyme;

import java.io.FileWriter;
import java.io.IOException;

public class CharcterStreamExample {

	public static void main(String[] args) throws IOException {
	FileWriter fw=new FileWriter("output.txt");
	fw.write("Hello java  file write stream");
	fw.write("Here is file write stream from character stream");
	System.out.println("File written successfuly");
	fw.close();
	}
	
	
	

}
