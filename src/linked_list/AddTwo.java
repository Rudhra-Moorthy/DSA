package linked_list;

import java.util.Scanner;

public class AddTwo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		// List 1
		System.out.println("Enter the elements of List 1: ");
		ListNode list1 = null;
		int mData = sc.nextInt();
		while(mData >= 0) {
			list1 = insert(list1, mData);
			mData = sc.nextInt();
		}
		
		// List 2
		System.out.println("\nEnter the elements of List 2: ");
		ListNode list2 = null;
		int nData = sc.nextInt();
		while(nData >= 0) {
			list2 = insert(list2, nData);
			nData = sc.nextInt();
		}
		
		ListNode result = addTwo(list1, list2);
		print(result);
		sc.close();
		
	}

	private static void print(ListNode head) {
		
		ListNode temp = head;
		while(temp != null) {
			System.out.print(temp.data + " ");
			if(temp.next != null) {
				System.out.print("-> ");
			}
			temp = temp.next;
		}
		
	}

	private static ListNode addTwo(ListNode l1, ListNode l2) {
		
		ListNode result = new ListNode(Integer.MIN_VALUE);
		ListNode temp = result;
		
		int carry = 0;
		while(l1 != null || l2 != null || carry != 0) {
			int x = (l1 != null) ? l1.data : 0;
			int y = (l2 != null) ? l2.data : 0;
			
			int sum = x + y + carry;
			carry = sum / 10;
			
			temp.next = new ListNode(sum % 10);
			temp = temp.next;
			
			l1 = l1.next;
			l2 = l2.next;
		}
		return result.next;		
	}

	// Insertion 
	private static ListNode insert(ListNode head, int mData) {
		
		// Create a new Node
		ListNode newNode = new ListNode(mData);
		
		if(head == null) {
			return newNode;
		}
		
		ListNode temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		
		// Link the new node
		temp.next = newNode;
		
		return head;
	}

}
