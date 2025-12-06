package practicebyme;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListExample {

	public static void main(String[] args) {
		ArrayList<String> a=new ArrayList<String>();
		a.add("volvo");
		a.add("BMW");
		a.add("Ford");
		a.add(0,"Car list");
		Collections.sort(a);
		Iterator<String> i= a.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		for(String s:a) {
			System.out.println("+++"+s);
		}
		a.remove(0);
		System.out.println(a);
		a.set(0, "Car list");
		System.out.println(a.get(0));
	}

}
