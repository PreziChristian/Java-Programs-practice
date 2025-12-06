package practice;

public class Pattern1 {

	public static void main(String[] args) {
		for(int i=4;i>=1;i--) {
			for(int m=1;m>1;m--) {
				System.out.print(" ");
			}
			System.out.print(" "+"V");
			for(int k=i;k>=1;k--) {
				System.out.print(" ");
			}
			if(i!=1) {
			System.out.println("V");
			}
		}

	}

}
