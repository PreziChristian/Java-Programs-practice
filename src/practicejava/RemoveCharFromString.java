package practicejava;

import java.util.Scanner;

public class RemoveCharFromString {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String str=sc.nextLine();
		System.out.println("Enter Character you want to delete");
		char removechar=sc.next().charAt(0);
		String newString="";
		
		for(int i=0;i<str.length();i++) {	
			if(str.charAt(i)!= removechar) {
				newString=newString+str.charAt(i);
			}

		}
		System.out.println(newString);
		sc.close();
	}

}
