package com.arrays_1D;

import java.util.Scanner;

/* Given an integer array nums, find the subarray with the largest sum, and return its sum.
 * Explanantion: The subarray [4,-1,2,1] has the largest sum 6.*/

/* Input:
 * 9
 * -2 1 -3 4 -1 2 1 -5 4
 * 
 * Output: 6
 */

// Kadane's Algorithm
public class MaximumSubArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(threeSum(arr, n));
		sc.close();
		
	}

	private static int threeSum(int[] arr, int n) {
		
		int sum = 0;
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < n; i++) {
			sum += arr[i];
			if(max < Math.max(sum, max)) {
				max = Math.max(sum,  max);
			}
			if(sum < 0) {
				sum = 0;
			}
		}
		
		return max;
	}

}
