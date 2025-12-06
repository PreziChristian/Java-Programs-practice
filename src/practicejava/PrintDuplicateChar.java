package practicejava;

import java.util.Scanner;

public class PrintDuplicateChar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String s=sc.nextLine(),duplicate = "";
		char c = 0;
		for(int i=0;i<s.length();i++) {
		c=s.charAt(i);
			boolean isduplicate=false;
		
			for(int k=0;k<i;k++) {
				if(s.charAt(k)==c) {
					isduplicate=true;
					break;
				}
			}
			if(isduplicate) {
				continue;
			}
			int count=0;
			for(int j=i+1;j<s.length();j++) {
				
				if(s.charAt(i)==s.charAt(j) && duplicate.isBlank()) {
					
					count++	;		}
			}
			
		
		if(count>0) {
			int c1=count+1;
			System.out.println(s.charAt(i)+ " : "+c1);
		}
		}
		sc.close();
	}

}
