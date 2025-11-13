package com.arrays_1D;

import java.util.Scanner;

/* You are given an integer array nums. You are initially positioned at the array's first index, 
 * and each element in the array represents your maximum jump length at that position.
 * Return true if you can reach the last index, or false otherwise. */

/* Input:
 * 5
 * 2 3 1 1 4
 * 
 * Output: true
 */

public class JumpGame {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(jumpGame(arr, n));
		sc.close();
		
	}

	private static boolean jumpGame(int[] arr, int n) {
		
		int reach = 0;
		for(int i = 0; i <= reach; i++) {
			
			if(i + arr[i] > reach) {
				reach = arr[i] + i;
			}
			if(reach == n - 1) {
				return true;
			}
			
		}
		 
		return false;
	}

}
