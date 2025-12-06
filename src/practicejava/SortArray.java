package practicejava;

import java.util.Scanner;

public class SortArray {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		int[] a= new int[5];
		
		for(int i=0;i<a.length;i++) {
			System.out.println("enter element");
			a[i]=sc.nextInt();	
		}
		int max=a[0];
		int min=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
		}
		
	for(int r:a) {
		System.out.println(r);
	}
	System.out.println("----------------");
		System.out.println(max);
		System.out.print(min);
	}

}
