package com.arrays_1D;

import java.util.Scanner;

/* You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * You want to maximize your profit by choosing a single day to buy one stock and choosing a 
 * different day in the future to sell that stock.
 * Return the maximum profit you can achieve from this transaction. 
 * If you cannot achieve any profit, return 0. 
 */

/* Input:
 * 6
 * 7 1 5 3 6 4
 *  
 * Output: 6 
 */

public class BuyAndSell {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] price = new int[n];
		for(int i = 0; i < n; i++) {
			price[i] = sc.nextInt();
		}
		
		int result = buyAndSell(price, n);
		System.out.println(result);
		sc.close();
		
	}

	// Time Complexity -> O(n)
	private static int buyAndSell(int[] price, int n) {
		
		int profit = 0;
		int bought = price[0];
		
		for(int i = 1; i < n; i++) {
			if(bought < price[i]) {
				
				if(profit < (price[i] - bought)) {
					profit = price[i] - bought;
				}
				
			}else {
				bought = price[i];
			}
		}
		
		return profit;
	}

}
