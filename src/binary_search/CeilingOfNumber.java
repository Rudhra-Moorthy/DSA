package binary_search;

import java.util.Scanner;

	/* 
	 * If the input array in the sorted Order, 
	 * then first apply binary search.
	 * 
	 */

public class CeilingOfNumber {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);

		int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
		int target = in.nextInt();

		int result = ceiling(arr, target);
		System.out.println("The ceiling of the " + target + ": " + result);

		in.close();

	}

	// Ceiling -> Smallest number that is greater than or equal to the number.
	static int ceiling(int[] arr, int target) {

		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] == target) {
				return arr[mid];
			} else if (target > arr[mid]) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}

		/*
		 * If the target element is not found and it satisfies the breaking condition of
		 * the binary search, then result will be the element at start index.
		 * 
		 */
		return arr[start];
	}

}
