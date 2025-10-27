package collectionprac;

import java.util.ArrayList;

public class Arraylist2 {

	public static void main(String[] args) {
		ArrayList n=new ArrayList();
		n.add("chole bhature");
		n.add("panner tikka");
		n.add("shahi panner");
		n.add("naan");
		
		ArrayList s=new ArrayList();
		s.add("masal dosa");
		s.add("idli");
		s.add("rasaam");
		
		s.add(2,"vada");
		
		System.out.println("North indian dishes before: "+n);
		System.out.println("south indian dishes before: "+s);
		
		n.addAll(s);
		System.out.println("north indian dishes after: "+n);
		System.out.println("size: "+n.size());
		
//		System.out.println((n.contains("naan")));
//		System.out.println(s.containsAll(n));
		
		System.out.println(n.remove("naan"));
		System.out.println(s.remove(1));
		System.out.println(n.remove(4));
		System.out.println(s);
		System.out.println(n);
		System.out.println(n.size());
	}

}
