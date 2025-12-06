package practicebyme;

import java.util.Scanner;

public class RemoveDuplicateFromArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new  int[10];
		int a2[]=new int[10];
		int newsize=0;
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			boolean isDuplicate=false;
			for(int j=0;j<newsize;j++) {
				
				if(arr[i]==arr[j]) {
					isDuplicate=true;
				}
				
				
			}
			if(!isDuplicate) {
				a2[newsize]=arr[i];
				newsize++;
			}
		}
		
		for(int i:a2) {
			System.out.println(i);
		}
		sc.close();
		
	}

}
