package com.arrays_1D;

/* Input: 
   4
   2 7 11 15
   18
*/

import java.util.Scanner;

public class TwoSum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		
		int[] result = twoSum(arr, n, target);
		for(int num: result) {
			System.out.print(num + " ");
		}
		
		sc.close();
		
	}

	// Time Complexity -> O(n^2)
	private static int[] twoSum(int[] arr, int n, int target) {
		
		int i, j;
		int[] result = new int[2];
		result[0] = -1; 
		result[1] = -1;		
		
		for(i = 0; i < n - 1; i++) {
			for(j = i + 1; j < n; j++) {
				if(arr[i] + arr[j] == target) {
					result[0] = i;
					result[1] = j;
					return result;
				}
			}
		}
		
		return result;
		
	}

}
