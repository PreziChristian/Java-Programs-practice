package practicebyme;

import java.util.HashSet;
import java.util.Iterator;

public class SetExample {

	public static void main(String[] args) {
		HashSet<String> hs=new HashSet<>();
		hs.add("Prezi");
		hs.add("Prince");
		hs.add("Princy");
		hs.add("Snehal");
		hs.add("Prince");
		
		Iterator<String> i= hs.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		
		System.out.println(hs);
		

	}

}
