package binary_search;

public class FindPositionInInfiniteSortedArray {

	public static void main(String[] args) {

		int[] arr = { 2, 3, 5, 6, 7, 8, 9, 10, 15, 19, 22, 45, 67, 89, 99 };
		int target = 15;
		int result = findPosition(arr, target);
		System.out.println(
				"The target " + target + " is found at " + result + "th position of the Infinite Sorted Array.");

	}

	private static int findPosition(int[] arr, int target) {

		int start = 0;
		int end = 1;

		while (target > arr[end]) {
			int newStart = end + 1;
			end = end + (end - start + 1) * 2;
			start = newStart;
		}

		return binarySearch(arr, target, start, end);
	}

	public static int binarySearch(int[] arr, int target, int start, int end) {

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] < target) {
				start = mid + 1;
			} else if (arr[mid] > target) {
				end = mid - 1;
			} else {
				return mid;
			}
		}
		return -1;

	}

}
