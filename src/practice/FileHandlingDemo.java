package practice;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingDemo {

	public static void main(String[] args) throws IOException {
		
		FileReader fr= new FileReader("F:\\Test Automation\\TrainingJava\\new.txt");
		int ch;
		while((ch=fr.read()) !=-1) {
			System.out.print((char) ch);
		}
	}

}
