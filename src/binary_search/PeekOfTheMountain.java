package binary_search;

public class PeekOfTheMountain {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 5, 6, 3, 2 };
		int peek = peekIndexInMountainArray(arr);
		System.out.println(peek);

	}

	private static int peekIndexInMountainArray(int[] arr) {

		int start = 0;
		int end = arr.length - 1;

		while (start < end) {

			int mid = start + (end - start) / 2;
			if (arr[mid] > arr[mid + 1]) {

				// You are in the desc part array
				// This may be a ans, but look at left
				end = mid;
			}
			if (arr[mid] < arr[mid + 1]) {
				// you are in the asc part of array
				start = mid + 1; // beacuse we know taht mid + 1 element > mid element
			}

		}

		// In the end, start == end pointing to the largest element because of the 2
		// conditions
		// Always , start and end trying to find max element in the checks
		// hence, when they are pointing ot just one element, this is the max element.
		// At every point of time for start and end, they have the best possible answer.
		return start;
	}

}
