package collectionprac;

import java.util.HashSet;
import java.util.Iterator;

public class Hashset1 {

	public static void main(String[] args) {
		HashSet h=new HashSet();
		h.add(4);
		h.add(6);
		h.add(-7);
		h.add("hi");
		h.add(null);
		h.add(null);
		h.add(20);
		h.add(45);
		h.add(6);
		System.out.println(h);
		for (Object obj : h) {
			System.out.println(obj);
		}
		Iterator i=h.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}

}
