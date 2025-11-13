package binary_search;

public class OrderAgnosticBinarySearch {

	public static void main(String[] args) {

		int[] arr = { 40, 10, 5, 2, 1 };
		int target = 10;
		System.out.println(orderAgnosticSearch(arr, target));
	}

	static int orderAgnosticSearch(int[] arr, int target) {

		int start = 0;
		int end = arr.length - 1;

		// To find out whether the array is sorted in Ascending or Descending order
		boolean isAsc = arr[start] < arr[end];

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] == target) {
				return mid;
			}

			// Ascending Order
			if (isAsc) {

				if (target < arr[mid]) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}

			}
			// Descending order
			else {

				if (target > arr[mid]) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}

			}
		}

		return -1;

	}

}
