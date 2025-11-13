package com.arrays_1D;

import java.util.Scanner;

// Find duplicates in a sorted array

/* Input : 
	8
	1 2 3 4 5 6 7 7
   Ouput: 7 
*/

public class FindDuplicates {

	
	// Time Complexity -> O(n)
	public static int findDuplicates(int[] arr, int n) {

		for (int i = 1; i < n; i++) {
			if (arr[i] == arr[i - 1]) {
				return arr[i];
			}
		}
		return -1;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		int result = findDuplicates(arr, n);
		System.out.println(result);
		sc.close();

	}

}
