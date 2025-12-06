package practicebyme;


class Gen<T>{
	T ob;
	Gen(T o){
		ob=o;
	}
	public T getData() {
		return ob;
	}
}

public class GenericsExample {
public static void main(String[] args) {
	
	Gen<Integer> iob=new  Gen<Integer>(100);
	System.out.println(iob.getData());
	
	Gen<String> iob2=new  Gen<String>("Prezi");
	System.out.println(iob2.getData());
	
	
}
	
}
