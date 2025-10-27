package collectionprac;

import java.util.TreeMap;

public class Treemap1 {

	public static void main(String[] args) {
		TreeMap t=new TreeMap();
		//t.put(null, 5);
		t.put(1,"hi");
		t.put(1,"hello");
		//t.put("hi","welcome");
		t.put(-6, null);
		System.out.println(t);
		System.out.println(t.descendingMap());
	}

}
