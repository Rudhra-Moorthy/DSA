package binary_search;

public class MountainArrayImpl implements MountainArray {

	private int[] arr;
	private int calls = 0;

	public MountainArrayImpl(int[] arr) {
		this.arr = arr;
	}

	@Override
	public int get(int index) {
		calls++;

		if (index < 0 || index >= arr.length) {
			throw new IndexOutOfBoundsException("Invalid Index: " + index);
		}
		return arr[index];
	}

	@Override
	public int length() {
		return arr.length;
	}

	public int getCalls() {
		return calls;
	}

}
