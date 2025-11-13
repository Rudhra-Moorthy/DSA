package binary_search;

public class RotatedBinartySearch_II {

	public static void main(String[] args) {

	}

	static int pivotInDuplicates(int[] arr) {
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
			if((arr[mid] == arr[start]) && (arr[mid] == arr[end])) {
				
				// Skip the duplicates
				// Note: What if these elements at start and end were the pivot ?
				if(arr[start] > arr[start + 1]) {
					return start;
				}
				start++;
				
				if(arr[end] > arr[end - 1]) {
					return end;
				}
				end--;
				
			}
				
			// Left side is sorted, so pivot should be in right
			else if((arr[start] < arr[mid]) || ((arr[start] == arr[mid]) && (arr[mid] > arr[end]))) {
					start = mid + 1;
			}
			else {
				end = mid - 1;
				
			}
		}

	return-1;
}

}
