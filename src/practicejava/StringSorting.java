package practicejava;

import java.util.Scanner;

public class StringSorting {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String str=sc.nextLine();
		char[]  arr= str.toCharArray();
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr.length;j++) {
				
				if(arr[i]<arr[j] && i!=j) {
					
					char temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
					
				}
			
			}
	

	}
		String str2=arr.toString();
		System.out.println(arr);
		sc.close();

	}
}

