package first;

public class LoopPractice {

	public static void main(String[] args) {
//		for(int i=1;i<=10;i++) {
//			if(i%2!=0) {
//				System.out.println(i);
//			}
//		
//	}
//		int sum=0;
//		for(int i=1;i<=5;i++) {
//			sum=sum+i;
//			System.out.println(sum);
//		}
		int i=1,sum1=0;
		while(i<=5) {
			sum1=sum1+i;
			System.out.println(sum1);
			i++;
		}
		int j=1,sum3=0;
		do {
			sum3=sum3+j;
			System.out.println(sum3);
			j++;
		}
		while(j<=5);

	}
	
}
