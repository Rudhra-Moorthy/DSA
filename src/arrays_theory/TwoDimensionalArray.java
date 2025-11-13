package arrays_theory;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDimensionalArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[][] arr = new int[3][3];

		for (int row = 0; row < arr.length; row++) {

			// Now take very column value
			for (int col = 0; col < arr[row].length; col++) {
				arr[row][col] = sc.nextInt();
			}

		}

		// Iterative Method to display a output
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr[row].length; col++) {
				
				System.out.print(arr[row][col] + " ");
				
			}
			System.out.println();
		}
		
		// Arrays.toString() method
		for (int row = 0; row < arr.length; row++) {
			System.out.println(Arrays.toString(arr[row]));
		}

		// Enhanced Forloop
		for(int[] a: arr) {
			System.out.println(Arrays.toString(a));
		}
		sc.close();

	}

}
