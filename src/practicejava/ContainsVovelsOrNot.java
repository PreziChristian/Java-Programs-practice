package practicejava;

import java.util.Scanner;

public class ContainsVovelsOrNot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String str=sc.nextLine();
		boolean contains=false;
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)=='a' ||  str.charAt(i)=='e'  || str.charAt(i)=='i' ||  str.charAt(i)=='o' || str.charAt(i)=='u' ||  str.charAt(i)=='A' || str.charAt(i)=='E' ||  str.charAt(i)=='I' || str.charAt(i)=='O' ||  str.charAt(i)=='U') {
				contains=true;
			}
			
		}
		if(contains==true) {
			System.out.println("contains");
		}
		else {
			System.out.println("Not contains");
		}
		sc.close();
	}

}
