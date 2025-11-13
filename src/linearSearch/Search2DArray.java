package linearSearch;

import java.util.Arrays;

public class Search2DArray {

	public static void main(String[] args) {

		int[][] arr = { 
				{ 23, 4, 1 }, 
				{ 18, 22, 3, 9 }, 
				{ 78, 99, 34, 56 }, 
				{ 18, 12 } 
		};

		int target = 18;

		System.out.println(Arrays.toString(search(arr, target))); // format of the return value {row, col}
		System.out.println("Maximum element in the 2D Array: " + max(arr));
		System.out.println("Minimum element in the 2D Array: " + min(arr));

	}

	// Return row and col as a Array
	static int[] search(int[][] arr, int target) {
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr[row].length; col++) {
				if (arr[row][col] == target) {
					return new int[] { row, col };
				}
			}
		}
		return new int[] { -1, -1 };
	}

	// Max element in Multi-Dimensional Array
	static int max(int[][] arr) {
		int max = Integer.MIN_VALUE;
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr[row].length; col++) {
				if (arr[row][col] > max) {
					max = arr[row][col];
				}
			}
		}
		return max;
	}
	
	// Min element in Multi-Dimensional Array
	static int min(int[][] arr) {
		int min = Integer.MAX_VALUE;
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr[row].length; col++) {
				if (arr[row][col] < min) {
					min = arr[row][col];
				}
			}
		}
		return min;
	}

}
