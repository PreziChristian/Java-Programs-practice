package practicejava;

import java.util.Scanner;

public class CountPercentageFromString {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String str=sc.nextLine();
		int countChar=0,countDigit=0,countSpecialChar=0;
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)>='0' && str.charAt(i)<='9') {
				
				countDigit++;
			}
			else if((str.charAt(i)>='a' && str.charAt(i)<='z' || str.charAt(i)>='A' && str.charAt(i)<='Z')) {
				countChar++;
			}
			else {
				countSpecialChar++;	
			}
			
		}
		int total = str.length();
        
        System.out.println("Characters: " + countChar);
        float charPercentage = (countChar * 100.0f) / total;
        System.out.println("Percentage of Characters: " + charPercentage + "%");
        
        System.out.println("Digits: " + countDigit);
        float digitPercentage = (countDigit * 100.0f) / total;
        System.out.println("Percentage of Digits: " + digitPercentage + "%");
        
        System.out.println("Special Characters: " + countSpecialChar);
        float specialPercentage = (countSpecialChar * 100.0f) / total;
        System.out.println("Percentage of Special Characters: " + specialPercentage + "%");
		sc.close();


	}

}
