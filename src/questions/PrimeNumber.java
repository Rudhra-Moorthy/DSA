package questions;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		if(isPrime(n)) {
			System.out.println(n + " -> is a Prime Number.");
		}
		else {
			System.out.println(n + " -> is not a Prime Number.");
		}
		
		sc.close();
		
		
	}

	private static boolean isPrime(int n) {
		
		if(n <= 0) {
			return false;
		}
		
		int c = 2;
		
		while(c * c <= n) {
			if(n % c == 0) {
				return false;
			}
			c++;
		}
		
		return c * c > n;
	}

}
