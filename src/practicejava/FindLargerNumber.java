package practicejava;

public class FindLargerNumber {

	public static void main(String[] args) {
	
	
		int arr[]= {89,34,3,24,65,2,42,78};
		int max=arr[0];
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		
		System.out.println(max);

	}

}
