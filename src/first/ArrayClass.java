package first;

public class ArrayClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//			int arr[]= {1,2,3,4,5,6,7,8,9,1,2,24,45};
//			for(int i=0;i<arr.length;i++) {
//				System.out.println(arr[i]);
//			}
			
//			char arr2[]= {'A','B','C','D','E','F','G','H'};
//			for(int i=0;i<arr2.length;i++) {
//				System.out.println(arr2[i]);
//			}
			
			int a[][] ={ {1,2,6},{3,4,7},{5,6,6}};
			for(int i=0;i<a.length;i++) {
				for(int j=0;j<a.length;j++) {
					System.out.print(a[i][j]+" ");
				}
				System.out.println(" ");
			}
			
			String phone[][] ={{"Samsung","Nokia"},{"Vivo","Apple"}};
			for(int i=0;i<phone.length;i++) {
				for(int j=0;j<phone.length;j++) {
					System.out.print(phone[i][j]+ "\t");
					
				}
				System.out.println(" ");
				
			}
			
	}

}
