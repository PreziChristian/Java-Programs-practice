package practicebyme;

class  Example12 extends Thread{
	
	public void run() {
		for (int i = 1; i <= 5; i++) {
            System.out.println("Thread running: " + i);
        }
	}
}

public class ThreadExample  {

	public static void main(String[] args)  {
		Example12 e=new Example12();
		Example12 e2=new Example12();
		e.start();
		e2.start();
	}

}
