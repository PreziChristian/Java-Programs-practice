package practicebyme; 

import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandlingExample {
String filename="new.txt";
String data="I am learning file handling";

	public static void main(String[] args)  {
	
	FileHandlingExample fh=new FileHandlingExample();
	try {
	fh.writeData(fh.data);
	fh.readData();
	}
	catch(Exception e) {
		System.out.println(e);
	}

	}

	
	public void writeData(String data) throws IOException {
		FileOutputStream fos=new FileOutputStream(filename);
		fos.write(data.getBytes());
		System.out.println("Successfully write");
		fos.close();
	}
	
	public void readData() throws IOException {
		
		FileInputStream fis=new FileInputStream(filename);
		int i;
		while((i=fis.read())!= -1) {
			System.out.print((char)i);
		}
		fis.close();
	}
}
