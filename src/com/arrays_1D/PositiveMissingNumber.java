package com.arrays_1D;

import java.util.Scanner;

/* Given an unsorted integer array nums, return the smallest missing positive integer.
You must implement an algorithm that runs in O(n) time and uses constant extra space. */

/* Input: 
 * 4
 * -1 2 3 4
 * 
 * Output: 1
 */

public class PositiveMissingNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(findPositiveissingNumber(arr, n));
		sc.close();
		
	}

	private static int findPositiveissingNumber(int[] arr, int n) {
		
		for(int i = 0; i < n; i++) {
			if(arr[i] <= 0 || arr[i] > n) {
				arr[i] = n + 1;
			}
		}
		
		for(int i = 0; i < n; i++) {
			int index = Math.abs(arr[i]);
			if(index > n) {
				continue;
			}
			index--;
			if(arr[index] > 0) {
				arr[index] = -arr[index];
			}
		}
		
		for(int i = 0; i < n; i++) {
			if(arr[i] > 0) {
				return i + 1;
			}
		}
		
		return n + 1;
	}

}
