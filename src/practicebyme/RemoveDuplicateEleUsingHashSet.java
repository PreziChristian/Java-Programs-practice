package practicebyme;

import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicateEleUsingHashSet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new  int[10];
		HashSet<Integer> hs=new HashSet<>();
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			hs.add(arr[i]);
		}
		
		for(int i:hs) {
			System.out.println(" ::: "+i);		}

sc.close();
	}


}
