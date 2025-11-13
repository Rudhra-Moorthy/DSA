package binary_search;

public class RotatedBinaruSearch {

	public static void main(String[] args) {
		int[] arr = { 4, 5, 6, 7, 0, 1, 2 };
		int target = 1;
		System.out.println(pivotBinarySearch(arr, target));
	}

	static int pivotBinarySearch(int[] arr, int target) {
		int pivot = pivot(arr);

		// If you did not find a pivot, it means array is not rotated.
		if (pivot == -1) {
			// just do normal binary Search...
			return binarySearch(arr, target, 0, arr.length - 1);
		}

		// If pivot is found, We have two ascending sorted array
		if (arr[pivot] == target) {
			return pivot;
		}

		// If the target is greater than equal to the start element
		if (target >= arr[0]) {
			return binarySearch(arr, target, 0, pivot - 1);
		}

		if (target <= arr[0]) {
			return binarySearch(arr, target, pivot + 1, arr.length - 1);
		}

		return -1;

	}

	private static int binarySearch(int[] arr, int target, int start, int end) {

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] > target) {
				end = mid - 1;
			} else if (arr[mid] < target) {
				start = mid + 1;
			} else {
				return mid;
			}
		}
		return -1;

	}

	static int pivot(int[] arr) {
		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			int mid = start + (end - start) / 2;

			if (mid < end && arr[mid] > arr[mid + 1]) {
				return mid;
			}
			if (start < mid && arr[mid] < arr[mid - 1]) {
				return mid - 1;
			}

			if (arr[mid] <= arr[start]) { // start >= mid
				end = mid - 1;
			} else { // start <= mid
				start = mid + 1;
			}
		}

		return -1;
	}

}
