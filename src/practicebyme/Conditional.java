package practicebyme;

import java.util.Scanner;

public class Conditional {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number 1");
		int num1=sc.nextInt();
		System.out.println("Enter Second Number");
		int num2=sc.nextInt();
		if(num1>num2) {
			System.out.println("Number 1 is larger");
		}
		else if(num2>num2){
			System.out.println("Number 2 is larger");
		}
		else {
			System.out.println("Both are same");
		}
		sc.close();
	}

}
