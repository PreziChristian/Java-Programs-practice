package practicejava;

import java.util.Scanner;

public class CheckPallindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String str=sc.next(),temp="";
		
		for(int i=0;i<str.length();i++) {
			
			temp=str.charAt(i)+temp;
			
		}

		System.out.println(temp);
		if(str.equals(temp)) {
			System.out.println("It is pallindrome");
		}
		else {
			System.out.println("It is not pallindrome");
		}
		
		sc.close();
		
	}

}
