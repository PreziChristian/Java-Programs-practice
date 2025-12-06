package practicebyme;

abstract class Appliance{
	
	abstract void turnOn();
}

class Fan extends Appliance{
	public void turnOn() {
		
		System.out.println("Turn on");
	}
}
class Light extends Appliance{
public void turnOn() {
		
		System.out.println("Turn on");
	}	
}

public class AbsractExample {

	public static void main(String[] args) {
	
		Fan f=new Fan();
		f.turnOn();
		Light l=new Light();
		l.turnOn();

	}

}
