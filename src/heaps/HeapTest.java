package heaps;

import java.util.ArrayList;

public class HeapTest {
	
	public static void main(String[] args) throws Exception{
		
		Heap<Integer> heap = new Heap<>();
		
		heap.insert(34);
		heap.insert(45);
		heap.insert(22);
		heap.insert(89);
		heap.insert(76);
		
		
		ArrayList<Integer> list  = heap.heapSort();
		System.out.println(list);
		
		MaxHeap<Integer> max = new MaxHeap<>();
		
		max.insert(4);
		max.insert(1);
		max.insert(3);
		max.insert(2);
		max.insert(16);
		max.insert(9);
		max.insert(10);
		max.insert(14);
		max.insert(8);
		
		ArrayList<Integer> list1 = max.heapSort();
		System.out.println(list1);
	
		
		
	}

}
