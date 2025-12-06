package first;

public class Practice {

	public static void main(String[] args) {
		
		String name="prepzddddi";
		boolean flag;
		String temp = null;
		int count=1;
		
		for(int i=0;i<name.length();i++) {
			flag=false;
			count=1;
			for(int j=i+1;j<name.length();j++) {
				
				if(name.charAt(i)==name.charAt(j)) {
					flag=true;
					count++;
					

				}
				
			}
			
				if(flag==true) {
				
				System.out.println(name.charAt(i)+ "  "+ count);
				
				
			}
			
			
	

		
			
		}
		
	}

}
