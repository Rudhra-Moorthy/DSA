package Sorting_Examples;

// range [1, n]

public class DuplicateNumber {
	
	public static void main(String[] args) {
		
		int[] arr = {1, 3, 4, 2, 2};
		int result = findDuplicate(arr);
		System.out.println(result);
		
	}

	private static int findDuplicate(int[] arr) {
		
		int i = 0; 
		while(i < arr.length) {
			if(arr[i] != i + 1) {
				int correct = arr[i] - 1;
				if(arr[i] < arr.length && arr[i] != arr[correct]) {
					swap(arr, i, correct);
				}
				else {
					return arr[i];
				}
			}
			else {
				i++;
			}
		}
		
		return -1;		
	}

	private static void swap(int[] arr, int first, int second) {
		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
		
	}

}
