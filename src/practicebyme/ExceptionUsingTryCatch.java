package practicebyme;

import java.util.Scanner;

public class ExceptionUsingTryCatch {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int num1=34;
		int num2=0;
		
		int arr[]=new int[5];
		
		
		try {
			
			for(int i=0;i<6;i++) {
			
				arr[i]=sc.nextInt();
				
			
			}
			for
			(int i:arr) {
				System.out.println(i);
			}
			System.out.println(num1/num2);
		}
		
		catch(ArrayIndexOutOfBoundsException  i) {
			System.out.println("Index out of bound exception");
		}
		catch(ArithmeticException a) {
			System.out.println(a);
		}
		
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			sc.close();
		}
	}

}
