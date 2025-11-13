package linked_list;

import java.util.Scanner;

/*
  	Time complexity -> O(n)
	Space Complexity -> O(1)
*/

public class MergeTwoSortedLinkedList {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// Input for first list
		System.out.println("Enter the size of the first list: ");
		int m = sc.nextInt();
		ListNode list1 = null;
		System.out.println("Enter the elements for the first list");
		for(int i = 1; i <= m; i++) {
			int data = sc.nextInt();
			list1 = insert(list1, data);
		}
		
		// Input for second list
		System.out.println("Enter the size of the second list: ");
		int n = sc.nextInt();
		ListNode list2 = null;
		System.out.println("Enter the elements for the second list");
		for(int i = 1; i <= n; i++) {
			int data = sc.nextInt();
			list2 = insert(list2, data);
		}
		
		// Merge two lists
		ListNode result = mergeTwoSortedLists(list1, list2);
		
		System.out.println("Merged Sorted List: ");
		print(result);
		
		sc.close();
		
	}

	private static void print(ListNode head) {
		
		ListNode temp = head;
		
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
		
	}

	private static ListNode mergeTwoSortedLists(ListNode list1, ListNode list2) {
		
		// Create a dummy node
		ListNode returnNode = new ListNode(Integer.MIN_VALUE);
		
		// Create a copy of the dummy to iterate
		ListNode node = returnNode;
		
		while(list1 != null && list2 != null) {
			
			if(list1.data <= list2.data) {
				returnNode.next = list1;
				list1 = list1.next;
			}
			else {
				returnNode.next = list2;
				list2 = list2.next;
			}
			returnNode = returnNode.next;
			
		}
		
		// Remaining node
		if(list1 == null) {
			returnNode.next = list2;
		}
		else if(list2 == null) {
			returnNode.next = list1;
		}
		
		return node.next;
	}

	private static ListNode insert(ListNode head, int data) {
		
		// Create a new node
		ListNode newNode = new ListNode(data);
		
		if(head == null) {
			return newNode;
		}
		
		ListNode temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		
		// Link the new node
		temp.next = newNode;
		
		// return the head node
		return head;
	}

}
