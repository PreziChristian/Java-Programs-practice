package practicejava;

import java.util.Scanner;

public class StringContainsSpecialCharcter {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String str=sc.nextLine();
		boolean contains=false;
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)>='0' && str.charAt(i)<='9'  || str.charAt(i)>='a' && str.charAt(i)<='z' || str.charAt(i)>='A' && str.charAt(i)<='Z' ) {
				contains=true;
			}
			
		}
		if(contains==true) {
			System.out.println("Not contains");
		}
		else {
			System.out.println("contains");
		}
		sc.close();
	}

}
