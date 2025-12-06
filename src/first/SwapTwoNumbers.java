package first;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		int a=10,b=20,c;
//		c=a;
//		a=b;
//		b=c;
//		System.out.println("a value after swapping "+a);
//		System.out.println("b value after swapping "+b);
		
		//swap variable without third variable
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("a value after swapping "+a);
		System.out.println("b value after swapping "+b);
	}

}
