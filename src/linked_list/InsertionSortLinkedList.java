package linked_list;

import java.util.Scanner;

public class InsertionSortLinkedList {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the list elements: ");
		ListNode head = null;
		int data = sc.nextInt();
		while (data >= 0) {
			head = insert(head, data);
			data = sc.nextInt();
		}

		ListNode sortedList = insertionSortedList(head);
		print(sortedList);

		sc.close();

	}

	private static void print(ListNode head) {

		ListNode temp = head;

		while (temp != null) {
			System.out.print(temp.data + " ");
			if (temp.next != null) {
				System.out.print("-> ");
			}
			temp = temp.next;
		}

	}

	// Sorting a linked list using insertion Sort
	private static ListNode insertionSortedList(ListNode head) {

		ListNode result = new ListNode(Integer.MIN_VALUE);

		if (head == null || head.next == null) {
			return head;
		}

		ListNode curr = head;

		while (curr != null) {
			ListNode prev = result;
			ListNode next = curr.next;

			while (prev.next != null && prev.next.data < curr.data) {
				prev = prev.next;
			}

			// Insert the node b/w prev and prev.next
			curr.next = prev.next;
			prev.next = curr;

			// update the curr pointer the next node in the original list
			curr = next;

		}

		return result.next;

	}

	// Insert function
	private static ListNode insert(ListNode head, int data) {

		// create a new node
		ListNode newNode = new ListNode(data);

		if (head == null) {
			return newNode;
		}

		ListNode node = head;

		while (node.next != null) {
			node = node.next;
		}

		// Link the new node
		node.next = newNode;

		return head;
	}

}
