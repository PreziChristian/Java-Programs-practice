package practicejava;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String name=sc.next();
		System.out.println("Before reverse name :" + name);
		char c;
		String revName = "";
		for(int i=name.length()-1;i>=0;i--) {
			
			c=name.charAt(i);
			revName=revName+ c;
		
		}
		sc.close();
		System.out.println("After reverese name :"+revName);

	}

}
