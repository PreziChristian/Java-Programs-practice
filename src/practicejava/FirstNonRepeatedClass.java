package practicejava;

import java.util.*;
public class FirstNonRepeatedClass {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String s=sc.next();
		char c = 0;
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			
			boolean repeated=false;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)  || i!=j) {
					repeated=true;
					break;
				}
				
				
			}
			
			if(repeated==false) {
				c=s.charAt(i);
				found=true;
				break;
			}
		}
			if(found) {
				  System.out.println("First non-repeated character: " + c);
	        } else {
	            System.out.println("No non-repeated character found.");
			}
			sc.close();
		}
	}


