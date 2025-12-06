package practicebyme;

import java.util.Scanner;

public class FindMAxMinNumFromArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new  int[10];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		int min=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]>max) {
					max=arr[i];	
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("Max is" +max);
		System.out.println("Min  is"+min);
		sc.close();
	}

}
