package collectionprac;

import java.util.HashMap;

public class Hashmap1 {

	public static void main(String[] args) {
		HashMap h=new HashMap();
		h.put(1, "hi");
		h.put(null, 6);
		h.put("hi","welcome");
		h.put(-6, null);
		h.put(null, "hello");
		System.out.println(h);
	}

}
