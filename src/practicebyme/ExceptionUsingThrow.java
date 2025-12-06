package practicebyme;

import java.util.Scanner;



class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}
public class ExceptionUsingThrow {

	Scanner  sc=new Scanner(System.in);
	int age;
	
	
	public static void main(String[] args)  {
		ExceptionUsingThrow c=new ExceptionUsingThrow();
		try {
			c.checkNumber();
		} catch (NegativeNumberException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	void checkNumber() throws NegativeNumberException{
		System.out.println("Enter age");
		age=sc.nextInt();
		
		if(age<0) {
			
			System.out.println("Age not display");
			
		}
	}

}
