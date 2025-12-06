package practicejava;

import java.util.Scanner;

public class CountCharOccurance {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String");
		String s=sc.next();
		
		for(int i=0;i<s.length();i++) {
			int count=1;
			  boolean alreadyCounted = false;
			  char current = s.charAt(i);
	            for (int k = 0; k < i; k++) {
	                if (s.charAt(k) == current) {
	                    alreadyCounted = true;
	                    break;
	                }
	            }
	            if (alreadyCounted) {
	                continue;
	            }
			for(int j=0;j<s.length();j++) {
				
				if(s.charAt(i)==s.charAt(j) && i!=j) {
					
					count++;
				}
			}
		
			
			
			System.out.println(s.charAt(i)+" : "+count);
			sc.close();	
		}
		
		

	}

}
