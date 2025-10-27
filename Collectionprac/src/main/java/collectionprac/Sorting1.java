package collectionprac;

import java.util.ArrayList;
import java.util.Collections;

public class Sorting1 {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(3);
		a.add(6);
		a.add(-5);
//		a.add(null);
//		a.add("hi");
		a.add(60);
		a.add(100);
		
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
		
		Collections.reverse(a);
		System.out.println(a);

	}

}
