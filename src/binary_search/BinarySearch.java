package binary_search;

public class BinarySearch {

	public static void main(String[] args) {

		// Array must be a sorted-array
		int[] arr = {-18, -12, -4, 0, 2, 3, 4, 15, 18, 22, 45, 89, 99};
		int target = 22;
		System.out.println(binarySearch(arr, target));
	}

	// Time complexity -> O(log n)
	static int binarySearch(int[] arr, int target) {
		
		int start = 0;
		int end = arr.length - 1;
		
		while(start <= end) {
			
			// 1. find the mid
			int mid = start + (end - start) / 2;
			
			// 2. If the target is greater than mid-value, update the start pointer to mid + 1.
			if(target > arr[mid]) {
				start = mid + 1;
			}
			
			// 3. Tf the target is lesser than mid-value, update the end pointer to mid - 1.
			else if(target < arr[mid]) {
				end = mid - 1;
			}
			
			// 4. If the target is equal to mid-value, then return mid.
			else {
				return mid;
			}
			
		}
		return -1;
	}

}
