package practicebyme;


class Animal{
	public void sound() {
		System.out.println("Animal Sound");
	}
	
}
class Dog extends Animal{
	@Override
	public void sound() {
		System.out.println("Bark");
		super.sound();
	}
}
class Cat extends  Animal{
	@Override
	public void sound() {
		System.out.println("Meow");
		super.sound();
	}
}
public class InheritanceExample {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.sound();
		Cat c=new Cat();
		c.sound();

	}

}
