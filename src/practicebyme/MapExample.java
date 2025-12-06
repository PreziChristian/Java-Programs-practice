package practicebyme;

import java.util.HashMap;
import java.util.Set;

public class MapExample {

	public static void main(String[] args) {
		HashMap<Integer,Integer> hm=new HashMap<>();
		hm.put(1, 24);
		hm.put(5, 32);
		hm.put(4, 7);
		
		for(Integer i:hm.keySet()) {
			System.out.println(i+" : "+hm.get(i));
		}
	}

}
