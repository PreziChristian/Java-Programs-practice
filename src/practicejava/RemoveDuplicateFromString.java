package practicejava;

import java.util.Scanner;

public class RemoveDuplicateFromString {

	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String s=sc.next();
		System.out.println("Original String"+s);
		String newString="";
		for(int i=0;i<s.length();i++) {
			boolean isduplicate=false;
			for(int j=0;j<i;j++) {
				if(s.charAt(i)==s.charAt(j) && i!=j) {
				isduplicate=true;
				break;
				}
				
			}
			if(!isduplicate) {
				newString=newString+s.charAt(i);
			}
			
		}
		sc.close();
		System.out.println(newString);
	}
}
