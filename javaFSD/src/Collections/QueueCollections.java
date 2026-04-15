package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueCollections {
	public static void main(String[] args)
	{
//		 
//		Queue<Integer > Q = new LinkedList();
//		Q.add(1);
//		Q.add(2);
// 
//		Q.add(3);
// 
//		Q.add(4);
// 
//		Q.add(5);
//		
//		
//while(Q.size()>0)
//{
//	System.out.println(Q.poll());
//}
//		int[] arr= {1,2,3,4,5,6};
//		Queue<Integer > q = new LinkedList();
//		int last=arr[arr.length-1];
//		q.add(last);
//		for(int i=0;i<arr.length-1;i++)
//		{
//			q.add(arr[i]);
//		}
//		for(Integer i:q)
//		{
//			System.out.println(i);
//		}
//		 int arr[] = {5, 7, 8, 2, 4, 5, 6, 7, 12, 5};
//	        int k = 3;
//
//	        PriorityQueue<Integer> pq = new PriorityQueue<>();
//
//	        for (int num : arr) {
//	            pq.add(num);
//	        }
//
//	        for (int i = 1; i < k; i++) {
//	            pq.poll();  
//	        }
//
//	        System.out.println("K-th smallest:" + pq.peek());
		    HashSet set = new HashSet();

	        set.add("Java");
	        set.add(100);

	        ArrayList list = new ArrayList(set);

	        for (int i = 0; i < list.size(); i++) {
	            String s = (String) list.get(i);
	            System.out.println(s);
	        }
	}
}
