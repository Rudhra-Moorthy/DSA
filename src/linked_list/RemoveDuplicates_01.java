package linked_list;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicates_01 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the elements of the list: ");
		int data = sc.nextInt();
		ListNode head = null;

		while (data >= 0) {
			head = insert(head, data);
			data = sc.nextInt();
		}

		System.out.println("\nUsing Collections: ");
		ListNode removeDuplicates = removeDuplicates(head);
		print(removeDuplicates);
		
		System.out.println("\nOptimized Solutions: ");
		ListNode deleteDuplicates = deleteDuplicates(head);
		print(deleteDuplicates);
		

		sc.close();

	}
	
	// Without Collections -> Time complexity - O(n) & Space Complexity - O(1)
	private static ListNode deleteDuplicates(ListNode head) {
		
		ListNode prev = head;
		ListNode temp = head.next;
		
		while (temp != null) {
			if(temp.data == prev.data) {
				temp = temp.next;
				continue;
			}
			
			prev.next = temp;
			prev = temp;
			temp = temp.next;
		}
		
		return head;
	}

	// using collections -> Time complexity - O(n) & Space Complexity - O(n)
	private static ListNode removeDuplicates(ListNode head) {

		Set<Integer> seen = new LinkedHashSet<>();
		ListNode removed = new ListNode(Integer.MIN_VALUE);
		ListNode dummy = removed;

		ListNode curr = head;

		while (curr != null) {
			if (!seen.contains(curr.data)) {
				seen.add(curr.data);
				dummy.next = curr;
				dummy = dummy.next;
			}
			curr = curr.next;
		}
		dummy.next = null;

		return removed.next;
	}

	private static void print(ListNode head) {

		ListNode temp = head;

		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();

	}

	private static ListNode insert(ListNode head, int data) {

		// Create a new Node
		ListNode newNode = new ListNode(data);

		if (head == null) {
			return newNode;
		}

		ListNode temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}

		// link the new node
		temp.next = newNode;

		return head;
	}

}
