package practicejava;

import java.util.Scanner;

public class CountSmallAndCapitalChar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String str=sc.nextLine();
		int smallChar=0,capitalChar=0;
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)>='a' && str.charAt(i)<='z') {
				
				smallChar++;
			}
			else if(str.charAt(i)>='A' && str.charAt(i)<='Z') {
				capitalChar++;
			}
			else {
				continue;
			}
			
		}
		System.out.println("small Characters are :"+smallChar);
		System.out.println("Capital Charaters are :"+capitalChar);
		
		sc.close();
	}

}
