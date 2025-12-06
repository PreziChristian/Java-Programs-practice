package practicejava;



abstract class Shape{
	abstract void Draw();
}

public class A extends Shape{

	void Draw() {
		System.out.println("abstract");
	}
	public static void main(String[] args) {
		A obj=new A();
		obj.Draw();
		

	}
}
