package practicebyme;

final class Example{ // we cannot extends final class 
	
	void example(){
		System.out.println("Hello");
	}
	
}

 class Example2{
	final void example2() {
		System.out.println("Hello");
	}
}

public class FinalExample  extends Example2{

	//cannot override final method
//	void example2() {
//		
//	}
	
	public static void main(String[] args) {
		final int age=18; // we cannot change the value of age because of final keyword
		System.out.println(age);
		

	}

}
