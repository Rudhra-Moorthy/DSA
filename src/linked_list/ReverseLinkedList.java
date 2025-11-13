package linked_list;

import java.util.Scanner;
import java.util.Stack;

public class ReverseLinkedList {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the elements of the list: ");
		int data = sc.nextInt();
		ListNode head = null;

		while (data != -1) {
			head = insert(head, data);
			data = sc.nextInt();
		}

		ListNode reversedList = reverseWithStack(head);
		ListNode reverseWithoutExtraSpace = reverseWithoutExtraSpace(head);

		System.out.println("Reversed List using Stack: ");
		print(reversedList);
		
		System.out.println("Reversed List using Without Stack: ");
		print(reverseWithoutExtraSpace);
		sc.close();

	}

	private static void print(ListNode head) {

		ListNode temp = head;

		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();

	}

	// Time Complexity -> O(n), Space Complexity -> O(n)
	private static ListNode reverseWithStack(ListNode head) {

		Stack<Integer> nodeValues = new Stack<>();

		while (head != null) {
			nodeValues.push(head.data);
			head = head.next;
		}

		ListNode reversedList = new ListNode(Integer.MIN_VALUE);
		ListNode ptr = reversedList;

		while (!nodeValues.isEmpty()) {
			ptr.next = new ListNode(nodeValues.pop());
			ptr = ptr.next;
		}

		return reversedList.next;
	}
	
	// Time Complexity -> O(n), Space Complexity -> O(1)
	private static ListNode reverseWithoutExtraSpace(ListNode head) {
		
		// If the head node is null, just return null.
		if(head == null) {
			return null;
		}
		
		// If the list has only one node, just return the head node.
		if(head.next == null) {
			return head;
		}
		
		ListNode prev = null;
		ListNode currNode = head;
		
		while(currNode != null) {
			ListNode currNext = currNode.next;
			currNode.next = prev;
			prev = currNode;
			currNode = currNext;
		}
		
		// return the reversed List
		head = prev;
		
		return head;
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

		return head;
	}

}
