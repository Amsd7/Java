package collectionprac;

import java.util.ArrayList;

public class Arraylist3 {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(4);
		a.add(56);
		a.add(-2);
		a.add(30);
		
		System.out.println(a);
		
		Object obj=30;
		 a.remove(obj);
		 System.out.println(a);

	}

}
