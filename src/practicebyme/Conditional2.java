package practicebyme;

import java.util.Scanner;

public class Conditional2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int num1=sc.nextInt();
		if(num1%2==0) {
			System.out.println("Number is even");
		}
		else {
			System.out.println("Number is odd");
		}
		
		sc.close();

	}

}
