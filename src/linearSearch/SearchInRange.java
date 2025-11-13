package linearSearch;

public class SearchInRange {

	public static void main(String[] args) {

		int[] arr = { 18, 12, -7, 3, 14, 22, 65 };
		int target = 3;

		System.out.println(search(arr, target, 1, 4));

	}

	static int search(int[] arr, int target, int start, int end) {

		if (arr.length == 0) {
			return -1;
		}

		for (int index = start; index <= end; index++) {
			if (arr[index] == target) {
				return index;
			}
		}

		// if the target present in the out of the range, should return -1.
		return -1;

	}

}
