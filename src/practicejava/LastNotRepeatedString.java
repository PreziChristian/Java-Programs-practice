package practicejava;

import java.util.Scanner;

public class LastNotRepeatedString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String s=sc.next();
		char c = 0;
		

		for(int i=0;i<s.length();i++) {
			boolean repeated=false;
			
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j) && i!=j) {
					repeated=true;
					break;
				}
			}
			
			if(!repeated) {
				c=s.charAt(i);	
			}
			
			
		}
		
		if(c!=0) {
			System.out.println("Last not repeated value "+c);
		}
		else {
			System.out.println("Not repeated value not found");
		}
		sc.close();

	}

}
