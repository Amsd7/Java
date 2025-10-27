package collectionprac;

import java.util.ArrayList;

public class Arraylist4 {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(3);
		a.add(-6);
		a.add(10);
		a.add(20);
		a.add(10);
		
		ArrayList b=new ArrayList();
		b.add(1);
		b.add(30);
		b.add(0);
		b.add(20);
		
		System.out.println(a);
		System.out.println(b);
		
		b.removeAll(a);
		System.out.println(a);
		System.out.println(b);
		
		a.clear();
		System.out.println(a);
				
				
				
	}

}
