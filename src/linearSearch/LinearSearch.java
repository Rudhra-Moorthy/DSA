package linearSearch;

public class LinearSearch {

	public static void main(String[] args) {

		int[] arr = { 23, 45, 1, 3, -3, -1, 78, 99, 100 };
		int target = 3;

		int result = linearSearch(arr, target);
		System.out.println("The target " + target + " is found at " + result + "th Index of the given array.");

	}

	// Search the element and return the index of the element
	static int linearSearch(int[] arr, int target) {

		// If array is empty
		if (arr.length == 0) {
			return -1;
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				return i;
			}
		}

		// If the target element is not present in the given array, should return -1.
		return -1;
	}
	
	// Search the element and the return the true if exist else return false
	static boolean linearSearch2(int[] arr, int target) {
		
		if(arr.length == 0) {
			return false;
		}
		
		for(int element : arr) {
			if(element == target) {
				return true;
			}
		}
		
		return false;
		
	}

}
