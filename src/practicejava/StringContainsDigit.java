package practicejava;

import java.util.Scanner;

public class StringContainsDigit {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String str=sc.nextLine();
		boolean containsdigit=false;
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)>='0' && str.charAt(i)<='9') {
				containsdigit=true;
			}
			
		}
		if(containsdigit==true) {
			System.out.println("Digit contains");
		}
		
		else {
			System.out.println("Not contains");
		}
		sc.close();
	}

}
