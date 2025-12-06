package practicebyme;


class Person{
	
	String name;
	int age;
	
	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
	
}
class Student extends Person{

	int rn=24;
	int marks=67;
	
	Student(){
		super("Prince",34);
	}
	
	void getData() {
		System.out.println(super.age+" " +super.name+" "+rn +" "+marks);
		
		
	}
}
public class InheritanceExam2 {

	public static void main(String[] args) {
		Student st=new Student();
		st.getData();

	}

}
