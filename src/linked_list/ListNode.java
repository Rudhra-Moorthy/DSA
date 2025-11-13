package linked_list;

public class ListNode {

	public int data;
	public ListNode next;

	public ListNode(int data) {
		this.data = data;
		this.next = null;
	}

	// Inserting a Node at Beginning
	public static ListNode insertAtBeginning(ListNode head, int data) {

		// Create a node to insert
		ListNode newNode = new ListNode(data);

		// Point the head node address to the new Node
		newNode.next = head;

		// Point the new node as a head node
		head = newNode;

		return head;
	}

	// Inserting a Node at End
	public static ListNode insertAtEnd(ListNode head, int data) {

		// Create a node to insert
		ListNode newNode = new ListNode(data);

		// Go to the end of the list
		ListNode ptr = head;
		while(ptr.next != null) {
			ptr = ptr.next;
		}
		
		// Assign the new node to the end of the list
		ptr.next = newNode;

		// Return the original head
		return head;
	}
	
	// Inserting a Node at any Position
	public static ListNode insertAtAnyPosition(ListNode head, int data, int position) {
		
		// Create a node to insert
		ListNode newNode = new ListNode(data);
		
		// Go to the node that previous to node to insert
		ListNode ptr = head;
		for(int i = 1; i < position - 1; i++ ) {
			ptr = ptr.next;
		}
		
		// Insert the node
		newNode.next = ptr.next;
		ptr.next = newNode;
		
		// Return the original head
		return head;
	}

	public static void traverseLinkedList(ListNode head) {

		// Do not change the head node in a linked-list
		ListNode temp = head;

		// Run the loop until the node is null
		while (temp != null) {

			// Print the data
			System.out.print(temp.data + " ");

			// Move the temp pointer to the next node
			temp = temp.next;

		}

	}

	// Deleting a node at beginning
	public static ListNode deletingFromBeginning(ListNode head) {

		// Move the head pointer to the next node
		head = head.next;
		return head;

	}

	// Deleting a node at last
	public static ListNode deletingFromLast(ListNode head) {

		// Do not change the head node
		ListNode temp = head;

		while (temp.next.next != null) {
			temp = temp.next;
		}

		// Node at before the last make it as null
		temp.next = null;

		// return the original node
		return head;

	}

	// Deleting a node at any position
	public static ListNode deletingAtAnyPosition(ListNode head, int position) {

		ListNode ptr = head;
		// move to the previous node of node to delete
		for (int i = 1; i < position - 1; i++) {
			ptr = ptr.next;
		}

		// Get the node to delete
		ListNode nodeToDelete = ptr.next;

		// Get the address of the next node that node to be deleted.
		ListNode nextNode = nodeToDelete.next;

		// Point to the next of Ptr
		ptr.next = nextNode;

		// return the original head node
		return head;
	}

	public static void main(String[] args) {

		ListNode l1 = new ListNode(4);
		ListNode l2 = new ListNode(8);
		ListNode l3 = new ListNode(15);
		ListNode l4 = new ListNode(20);
		ListNode l5 = new ListNode(25);
		ListNode l6 = new ListNode(30);

		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l5;
		l5.next = l6;
		l6 = null;

		traverseLinkedList(l1);
		System.out.println();

		ListNode head = deletingFromBeginning(l1);
		traverseLinkedList(head);
		System.out.println();

		ListNode headAfterDleteAtLast = deletingFromLast(head);
		traverseLinkedList(headAfterDleteAtLast);
		System.out.println();

		ListNode headDeletingAtAnyPosition = deletingAtAnyPosition(headAfterDleteAtLast, 2);
		traverseLinkedList(headDeletingAtAnyPosition);
		System.out.println();

		ListNode insertAtBeginning = insertAtBeginning(headDeletingAtAnyPosition, 2);
		traverseLinkedList(insertAtBeginning);
		System.out.println();
		
		ListNode insertAtEnd = insertAtEnd(insertAtBeginning, 28);
		traverseLinkedList(insertAtEnd);
		System.out.println();
		
		ListNode insertAtAnyPosition = insertAtAnyPosition(insertAtEnd, 10, 3);
		traverseLinkedList(insertAtAnyPosition);

	}

}
