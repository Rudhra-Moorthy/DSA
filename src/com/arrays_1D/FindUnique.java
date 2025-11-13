package com.arrays_1D;

import java.util.Scanner;

/* You are given with the array, and in the array only one unique element is present.
 * Just return that unique element from the array. */


/* Input:
 * 7
 * 2 3 1 6 3 6 2
 * 
 * Output: 1
 */

public class FindUnique {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(findUnique(arr, n));
		sc.close();
		
	}

	// Time Complexity -> O(n^2)
	private static int findUnique(int[] arr, int n) {
		
		for(int i = 0; i < n; i++) {
			int count = 1;
			for(int j = 0; j < n; j++) {
				if(i != j && arr[i] == arr[j]) {
					count++;
				}
			}
			if(count == 1) {
				return arr[i];
			}
		}
		
		return -1;
	}

}
