package first;

public class Encap {

	public static void main(String[] args) {
		A a=new A();
		a.setA(10);
		a.setB(20);
		int sum=a.getA()+a.getB();
		System.out.println(sum);

	}

}
