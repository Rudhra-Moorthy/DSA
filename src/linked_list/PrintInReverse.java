package linked_list;

import java.util.Scanner;
import java.util.Stack;

public class PrintInReverse {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the elements of the list: ");
		int data = sc.nextInt();
		ListNode head = null;

		while (data != -1) {
			head = insert(head, data);
			data = sc.nextInt();
		}

		System.out.println("Recursive Method: ");
		printInReverse(head);
		System.out.println("\nStack Method: ");
		printInReverseUsingStack(head);

		sc.close();

	}

	// Using Recursion -> Time Complexity - O(n) & Space Complexity - O(1)
	private static void printInReverse(ListNode head) {

		// terminating Condition
		if (head == null) {
			return;
		}

		// Recursive Call
		printInReverse(head.next);

		// Print the value
		System.out.print(head.data + " ");

	}

	private static ListNode insert(ListNode head, int data) {
		// Create a new node

		ListNode newNode = new ListNode(data);

		if (head == null) {
			return newNode;
		}

		ListNode temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}

		// Link the new node
		temp.next = newNode;

		// return the head node
		return head;

	}

	// Using Stack -> Time Complexity - O(n) & Space Complexity - O(n)
	private static void printInReverseUsingStack(ListNode head) {

		Stack<Integer> values = new Stack<>();

		// Add all the node to a stack
		while (head != null) {
			values.push(head.data);
			head = head.next;
		}

		// Print the values
		while (!values.isEmpty()) {
			System.out.print(values.pop() + " ");
		}

	}

}
