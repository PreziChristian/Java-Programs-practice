package practicebyme;

class Demo{
	private int age;
	private String name;
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
}

public class EncapsulationExample {

	public static void main(String[] args) {
	Demo d=new Demo();
	d.setAge(23);
	d.setName("Prezi");
	System.out.println(d.getAge());
	System.out.println(d.getName());
	}

}
