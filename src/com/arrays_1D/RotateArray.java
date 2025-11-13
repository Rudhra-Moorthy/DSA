package com.arrays_1D;

import java.util.Scanner;

/* Given an integer array nums, rotate the array to the right by k steps, where k is non-negative. */

/* Input: 
 * 7
 * 1 2 3 4 5 6 7
 * 3
 * 
 * Output: 5 6 7 1 2 3 4
 */

public class RotateArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int rotate = sc.nextInt();
		int[] result = rotateArray(arr, n, rotate);
		for(int num: result) {
			System.out.print(num + " ");
		}
		sc.close();
		
	}

	private static int[] rotateArray(int[] arr, int n, int rotate) {
		
		for(int i = 0; i < rotate; i++) {
			int temp = arr[n - 1];
			for(int j = arr.length - 1; j > 0; j--) {
				arr[j] = arr[j - 1];
			}
			arr[0] = temp;
		}
		return arr;
	}

}
