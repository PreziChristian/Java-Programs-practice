package practicebyme;

public class StringBufferandStringBuilder {

	public static void main(String[] args) {
	
		StringBuffer sb=new StringBuffer("Hiiii ");
		sb.append("Helllo");
		System.out.println(sb);

		System.out.println(sb.length());
		
		StringBuilder sb1=new StringBuilder("Hellloo");
		System.out.println(sb1);
		sb1.append("How are you?");
		System.out.println(sb1);
	}

}
