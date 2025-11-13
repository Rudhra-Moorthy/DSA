package questions;

import java.util.Scanner;

// 153 -> 1^3 + 5^3 + 3^3 -> 153 -> Armstrong Number

public class ArmstrongNumber {

	public static void main(String[] args) throws InterruptedException {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		if (isArmstrong(n)) {
			System.out.println(n + " -> is an Armstrong Number.");
		} else {
			System.out.println(n + " -> is not a Armstrong Number.");
		}
		
		for(int i = 100; i < 1000; i++) {
			if(isArmstrong(i)) {
				System.out.print(i + " ");
				Thread.sleep(2000);
			}
		}

		sc.close();

	}

	private static boolean isArmstrong(int n) {

		int original = n;
		int sum = 0;

		while (n > 0) {
			int rem = n % 10;
			sum += rem * rem * rem;
			n /= 10;
		}
		
		return sum == original;
	}

}
