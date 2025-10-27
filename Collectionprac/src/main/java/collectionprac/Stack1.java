package collectionprac;

import java.util.Stack;

public class Stack1 {

	public static void main(String[] args) {
		Stack s=new Stack();
		s.push(1);
		s.push(-3);
		s.push(null);
		s.push(0);
		s.push("hi");
		s.push(2.4);
		s.push(100);
		System.out.println(s);
		System.out.println(s.search(3));
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s.peek());
		System.out.println(s.pop());
	}

}
