package com.arrays_1D;

import java.util.Scanner;

/* Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than ⌊n / 2⌋ times.
 * You may assume that the majority element always exists in the array. 
 */

/* Input:
 * 3
 * 3 2 3
 * 
 * Output: 3
 */

public class MajorityWins {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(majorityWins(arr, n));
		sc.close();
		
	}

	private static int majorityWins(int[] arr, int n) {
		
		int count = 1, majority = arr[0];
		for(int i = 1; i < n; i++) {
			if(arr[i] == majority) {
				count++;
			}
			else {
				count--;
				if(count == 0) {
					count = 1;
					majority = arr[i];
				}
			}
		}
		
		return majority;
	}

}
