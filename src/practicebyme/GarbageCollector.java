package practicebyme;

public class GarbageCollector {

	public static void main(String[] args) {
		GarbageCollector gc=new GarbageCollector();
		gc=null;
		System.gc();
		

	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize method called");
		super.finalize();
	}

}
