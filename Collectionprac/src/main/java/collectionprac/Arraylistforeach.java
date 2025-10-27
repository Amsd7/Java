package collectionprac;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Arraylistforeach {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(3);
		a.add(6);
		a.add(-5);
		a.add(null);
		a.add("hi");
		a.add(60);
		a.add(100);
		
		System.out.println(a);
		System.out.println("accessing each one by using get(index)");
		for(int i=0;i<a.size();i++) {
			System.out.println(a.get(i));
		}
		System.out.println("-----------------------------------------------");
		
		System.out.println("accessing each one using for each loop");
		for (Object obj : a) {
			System.out.println(obj);
		}
		System.out.println("-----------------------------------------------");
		
		Iterator i=a.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println("-----------------------------------------------");
		
		ListIterator li=a.listIterator();
		System.out.println("forward direction");
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		
		System.out.println("backward direction");
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
		
	}

}
