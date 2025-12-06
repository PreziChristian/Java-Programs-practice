package first;

public class Object
{
	int num1=10,num2=20,c;

	public static void main(String[] args) {
		Object obj=new Object();
		//obj.swap();
		int a=19,b=30;
		obj.compare(a,b);

	}
	public void swap() {
		c=num1;
		num1=num2;
		num2=c;
		System.out.println(num1+" "+num2);
	
	}
	
	public void compare(int a,int b) {
		if(a==b) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
	}

}
