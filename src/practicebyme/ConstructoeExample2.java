package practicebyme;

public class ConstructoeExample2 {

	int id;
	String  name;
	ConstructoeExample2(int id,String name){
		this.name=name;
		this.id=id;
	}
	
	void getData() {
		System.out.println("id ==" +this.id+ "  name = "+this.name);
	}
	
	
	public static void main(String[] args) {
		ConstructoeExample2 c=new ConstructoeExample2(4,"Prezi");
		
		c.getData();
	}

}
