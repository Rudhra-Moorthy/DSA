package doubly_linked_list;

public class DoubleListNode {

	int data;
	DoubleListNode prev;
	DoubleListNode next;

	public DoubleListNode(int data) {
		this.data = data;
		prev = null;
		next = null;
	}

	// Insertion at Front
	public static DoubleListNode insertAtBeginning(DoubleListNode node, int data) {

		// Create a new node
		DoubleListNode newNode = new DoubleListNode(data);

		// Go to the head node
		while (node.prev != null) {
			node = node.prev;
		}

		// Link the new node at beginning
		newNode.next = node;
		node.prev = newNode;

		return node;

	}

	// Insertion at End
	public static DoubleListNode insertAtEnd(DoubleListNode node, int data) {

		// Create a new node
		DoubleListNode newNode = new DoubleListNode(data);

		// Go to end pointer of the linkedlist
		while (node.next != null) {
			node = node.next;
		}

		// Link the new node at end
		node.next = newNode;
		newNode.prev = node;

		return node;

	}

	// Insertin at any position
	public static DoubleListNode insertAtAnyPosition(DoubleListNode node, int data, int position) {

		// create a new node
		DoubleListNode newNode = new DoubleListNode(data);

		// Go to starting position
		while (node.prev != null) {
			node = node.prev;
		}

		for (int i = 1; i < position - 1; i++) {
			node = node.next;
		}

		// Link the new node
		DoubleListNode nextNode = node.next;

		// Link the new node to the next node
		newNode.next = nextNode;
		nextNode.prev = newNode;

		// Link the new node to the previous node
		node.next = newNode;
		newNode.prev = node;

		/*
		 * newNode.prev = node; newNode.next = node.next;
		 * 
		 * node.next.prev = newNode; node.next = newNode;
		 */

		return node;

	}

	// Deletion at Beginning
	public static DoubleListNode deleteAtFirst(DoubleListNode node) {

		// Go to the start
		while (node.prev != null) {
			node = node.prev;
		}

		// Update the pointers
		DoubleListNode temp = node.next;
		node.next = null;
		temp.prev = null;

		return temp;

	}

	// Deletion at End
	public static DoubleListNode deleteAtEnd(DoubleListNode node) {

		// Go to the end
		while (node.next != null) {
			node = node.next;
		}

		DoubleListNode temp = node.prev;
		node.prev = null;
		temp.next = null;

		return temp;

	}

	// Deleteion at Any Position
	public static DoubleListNode deleteAtAnyPosition(DoubleListNode node, int position) {
		
		// Go to Start
		while(node.prev != null) {
			node = node.prev;
		}
		
		// Go to the position
		for(int i = 1; i < position; i++) {
			node = node.next;
		}
		
		/* node.next.next.prev = node;
		node.next = node.next.next; */
		
		DoubleListNode temp = node.next;
		
		node.next.prev = node.prev;
		node.prev.next = node.next;
		node.next = null;
		node.prev = null;
		
		return temp;
		
	}

	// Traversing in forward direction
	public static void traversingFromBeginning(DoubleListNode node) {

		// Go to the starting node
		while (node.prev != null) {
			node = node.prev;
		}

		// Start traversing from beginning
		while (node != null) {
			System.out.print(node.data + " ");
			node = node.next;
		}

	}

	// Traversing in reverse direction
	public static void traversingfromEnd(DoubleListNode node) {

		// Go to end
		while (node.next != null) {
			node = node.next;
		}

		// Start traversing in reverse direction
		while (node != null) {
			System.out.print(node.data + " ");
			node = node.prev;
		}

	}

	public static void main(String[] args) {

		// Create nodes
		DoubleListNode l1 = new DoubleListNode(4);
		DoubleListNode l2 = new DoubleListNode(8);
		DoubleListNode l3 = new DoubleListNode(15);
		DoubleListNode l4 = new DoubleListNode(20);

		// Link the nodes
		l1.next = l2;
		l2.prev = l1;

		l2.next = l3;
		l3.prev = l2;

		l3.next = l4;
		l4.prev = l3;

		// iterate from first;
		/*
		 * DoubleListNode temp = l1; while(temp != null) { System.out.print(temp.data +
		 * " "); temp = temp.next; } System.out.println();
		 * 
		 * // Iterate from last temp = l4; while(temp != null) {
		 * System.out.print(temp.data + " "); temp = temp.prev; }
		 */

		System.out.print("Forward Direction: ");
		traversingFromBeginning(l3);

		System.out.print("\nReverse Direction: ");
		traversingfromEnd(l2);

		System.out.print("\n\nInserting a node at Beginning: ");
		DoubleListNode atBeginning = insertAtBeginning(l3, 2);
		System.out.print("\nLinked-List after insertion at beginning: ");
		traversingFromBeginning(atBeginning);

		System.out.print("\n\nInserting a node at End: ");
		DoubleListNode atEnd = insertAtEnd(atBeginning, 25);
		System.out.print("\nLinked-List after insertion at End: ");
		traversingFromBeginning(atEnd);

		System.out.print("\n\nInserting a node at Any Position: ");
		DoubleListNode atAnyPosition = insertAtAnyPosition(atEnd, 10, 4);
		System.out.print("\nLinked-List after insertion at Any Position: ");
		traversingFromBeginning(atAnyPosition);

		System.out.print("\n\nDeleting a node at Beginning: ");
		DoubleListNode deleteAtFirst = deleteAtFirst(atAnyPosition);
		System.out.print("\nLinked-List after deletion at beginning: ");
		traversingFromBeginning(deleteAtFirst);

		System.out.print("\n\nDeleting a node at End: ");
		DoubleListNode deleteAtEnd = deleteAtEnd(deleteAtFirst);
		System.out.print("\nLinked-List after deletion at end: ");
		traversingFromBeginning(deleteAtEnd);
		
		System.out.print("\n\nDeleting a node at Any Position: ");
		DoubleListNode deleteAtPosition = deleteAtAnyPosition(deleteAtEnd, 4);
		System.out.print("\nLinked-List after deletion at any position: ");
		traversingFromBeginning(deleteAtPosition);
		
	}

}
