package collectionprac;

import java.util.Vector;

public class Vector1 {

	public static void main(String[] args) {
		Vector v=new Vector();
		System.out.println(v.size());
		System.out.println(v.capacity());
		v.add(3);
		v.add(4);
		v.add(-7);
		v.add(null);
		v.add(37);
		v.add(85);
		v.add("hi");
		v.add(8);
		v.add(90);
		v.add(10);
		
		System.out.println(v);
		v.add(30);
		System.out.println(v);
		System.out.println(v.size());
		System.out.println(v.capacity());

	}

}
