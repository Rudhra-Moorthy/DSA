package com.arrays_1D;

import java.util.Scanner;

/* Given n non-negative integers representing an elevation map where the width of each bar is 1, 
   compute how much water it can trap after raining. */

/* Input: 
 * 12
 * 0 1 0 2 1 0 1 3 2 1 2 1
 * 
 * Output: 6
 */

public class StoreRainWater {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(storeRainWater(arr, n));
		sc.close();
		
	}

	private static int storeRainWater(int[] arr, int n) {

		int left = 0, right = arr.length - 1, totalWater = 0, maxLeft = 0, maxRight = 0;
		while (left < right) {
			if(arr[left] < arr[right]) {
				if(arr[left] > maxLeft) {
					maxLeft = arr[left];
				}
				else {
					totalWater += (maxLeft - arr[left]);
				}
				left++;
			}else {
				if(arr[right] >maxRight) {
					maxRight = arr[right];
				}
				else {
					totalWater += (maxRight - arr[right]);
				}
				right--;
			}
		}
		return totalWater;
		
	}

}
