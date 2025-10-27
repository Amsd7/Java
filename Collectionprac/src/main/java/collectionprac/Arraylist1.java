package collectionprac;

import java.util.ArrayList;

public class Arraylist1 {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		System.out.println(a.size());
		a.add(9);
		a.add(23);
		a.add("hi");
		a.add(null);
		a.add(false);
		a.add(-34);
		System.out.println(a);
		System.out.println(a.size());}

}
