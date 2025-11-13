package Sorting_Examples;

// Insertion sort example

public class Vehicle {

	private String type;
	private int priority;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getPriority() {
		return priority;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	public Vehicle(String type, int priority) {
		this.type = type;
		this.priority = priority;
	}

	@Override
	public String toString() {
		return type + " (Priority: " + priority + ")";
	}

}
