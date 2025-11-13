package linearSearch;

public class MinimumNumber {

	public static void main(String[] args) {

		int[] arr = { 18, 12, -7, 3, 14, 22, 65 };
		System.out.println(min(arr));

	}
	
	static int min(int[] arr) {
		
		// if the array has the single element, that be the minimum number in the array.
		if(arr.length == 0) {
			return arr[0];
		}
		
		int min = Integer.MAX_VALUE;
		
		for(int i = 0; i < arr.length; i++) {
			if(min > arr[i]) {
				min = arr[i];
			}
		}
		
		return min;
		
	}

}
