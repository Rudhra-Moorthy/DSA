package arrays_theory;

public class Max {

	public static void main(String[] args) {
		
		int[] arr = {1, 3, 23, 9, 18};
		System.out.println(max(arr));
	}

	static int max(int[] arr) {
		
		int max = Integer.MIN_VALUE;
		for(int i = 1; i < arr.length; i++) {
			if(max < arr[i]) {
				max = arr[i];
			}
		}
		return max;
		
	}
	
}
