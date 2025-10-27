package collectionprac;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueuePriorityqueue1 {

	public static void main(String[] args) {
		Queue q=new PriorityQueue();
		q.offer(4);
		//q.offer("hi");
		q.offer(-6);
		//q.offer(null);
		//q.offer(3.5);
		q.offer(2000);
		
		System.out.println(q);
		System.out.println(q.peek());
		
	}

}
