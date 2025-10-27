package collectionprac;

import java.util.LinkedHashMap;

public class Linkedhashmap1 {

	public static void main(String[] args) {
		LinkedHashMap h=new LinkedHashMap();
		h.put(1, "hi");
		h.put(null, 6);
		h.put("hi","welcome");
		h.put(-6, null);
		h.put(null, "hello");
		System.out.println(h);
	}

}
