package first;

public class Prac {

	public static void main(String[] args) {
		
		int num=121;
		int temp = 0 , div,result=0;
		int num2=num;
		while(num>0) {
			
			temp=num%10;
			System.out.println(temp);
			result=(result*10)+temp;
			num=num/10;
			
		}
		System.out.println(result);
		if(result==num2) {
			System.out.println("Armstrong number");
		}
		else {
			System.out.println("Not armstrong number");
		}
		
		
		
	}

}
