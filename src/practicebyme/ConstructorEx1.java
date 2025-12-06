package practicebyme;

public class ConstructorEx1 {

	int id;
	String name;
	
	ConstructorEx1(){
		this.id=2;
		this.name="Prezi";
	}
	
	public static void main(String[] args) {
		ConstructorEx1 c=new ConstructorEx1();
		System.out.println(c.id);
		System.out.println(c.name);
		
		
	}

}
