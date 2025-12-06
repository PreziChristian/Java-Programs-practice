package practicebyme;

public class StaticExample {

	static int age=19;
	
	
	public static void main(String[] args) {
	System.out.println(age);
	getData();
	age=78;
	System.out.println(age);
	
	
	
	}
	
	

	static void getData()
	{
		System.out.println(age);
	}
}


