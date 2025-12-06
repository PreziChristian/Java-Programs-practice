package first;

import java.util.LinkedList;
import java.util.ListIterator;

public class CollectionList {

	public static void main(String[] args) {
	
		LinkedList<Integer> list =new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(4);
		list.add(7);
		list.add(8);
		
		list.addFirst(200);
		list.addLast(400);
		System.out.println(list);
		System.out.println(list.get(3));
		list.remove(3);
		System.out.println(list.contains(7));
		list.push(8950);
		list.pop();
//		for(Integer i:list) {
//			System.out.println(i);
//		}
		
		ListIterator<Integer> itr= list.listIterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
