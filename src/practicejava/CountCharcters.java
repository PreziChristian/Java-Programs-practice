package practicejava;

import java.util.Scanner;

public class CountCharcters {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String str=sc.nextLine();
		int countChar=0,countDigit=0,countSpecialChar=0;
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)>='0' && str.charAt(i)<='9') {
				
				countDigit++;
			}
			else if(str.charAt(i)>='a' && str.charAt(i)<='z' || str.charAt(i)>='A' && str.charAt(i)<='Z') {
				countChar++;
			}
			else {
				countSpecialChar++;	
			}
			
		}
		System.out.println("Characters are :"+countChar);
		System.out.println("Digits are :"+countDigit);
		System.out.println("Special Characters are :"+countSpecialChar);
		sc.close();

	}

}
