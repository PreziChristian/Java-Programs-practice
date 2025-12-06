package first;

import java.util.HashSet;

public class CollectionSet {

	public static void main(String[] args) {
		//set is not contain duplicate values
		//hash set remove by value not by index
		
		
		HashSet<Integer> hs=new HashSet<>();
		hs.add(30);
		hs.add(40);
		hs.add(30);
		hs.add(50);
		System.out.println(hs);
		
		hs.remove(30);
		System.out.println(hs);
	}

}
