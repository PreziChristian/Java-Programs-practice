package first;

import java.util.HashMap;
import java.util.Map;


public class CollectionMap {

	public static void main(String[] args) {
		Map<Integer,Integer> maplist=new HashMap<>();
		maplist.put(1, 34);
		maplist.put(3, 5);
		maplist.put(5, 344);
		maplist.put(6, 35);
		maplist.put(7, 36);
		maplist.put(8, 50);
		
		for(Map.Entry<Integer, Integer> entry: maplist.entrySet()) {
			System.out.println(entry.getKey()+ "=" +entry.getValue());
		}
		
		for(Integer key: maplist.keySet()) {
			System.out.println(key+"-->"+maplist.get(key));
		}
	}

}
