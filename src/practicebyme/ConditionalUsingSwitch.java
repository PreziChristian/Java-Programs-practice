package practicebyme;

import java.util.Scanner;

public class ConditionalUsingSwitch {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter number 1");
		int num1=sc.nextInt();
		System.out.println("Enter number 2");
		int num2=sc.nextInt();
		System.out.println("Enter Sign ");
		char sign=sc.next().charAt(0);
		
		switch(sign) {
		
		case '+':
			System.out.println(num1+num2);
			break;
		case '-':
			System.out.println(num1-num2);
			break;
		case '*':
			System.out.println(num1*num2);
			break;
		case '/':
			System.out.println(num1/num2);
			break;
		default:
			System.out.println("enter valid sign");
			break;
		}
		
		sc.close();
	}

}
