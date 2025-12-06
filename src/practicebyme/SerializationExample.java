package practicebyme;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class ser implements Serializable{
	private String name;
	private int age;
	private String contact;
	
	ser(int age,String name,String contact){
		this.age=age;
		this.name=name;
		this.contact=contact;
	}
	void getData() {
		System.out.println("Age is"+age+"name is : "+name+"Conttact is :"+contact);
	}
	
}
public class SerializationExample {

	public static void main(String[] args) {
		ser s=new ser(12,"Prexi","3432");
		try (FileOutputStream file = new FileOutputStream("student.ser");
	             ObjectOutputStream out = new ObjectOutputStream(file)) {

	            out.writeObject(s);
	            System.out.println("Object serialized successfully!");

	        } catch (IOException e) {
	            e.printStackTrace();
	        
		
	        }
	}
	

}
