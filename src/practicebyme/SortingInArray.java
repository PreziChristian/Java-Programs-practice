package practicebyme;

import java.util.Scanner;

public class SortingInArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new  int[10];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			int temp=0;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		
		for(int a:arr) {
			System.out.println(a);
		}

		sc.close();
	}

}
