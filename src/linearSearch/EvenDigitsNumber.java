package linearSearch;

public class EvenDigitsNumber {

	public static void main(String[] args) {

		int[] nums = { 12, 345, 2, 6, 7996 };
		int result = findNumbers(nums);
		System.out.println("There are " + result + " Even Digits Numbers in the given input.");

	}

	public static int findNumbers(int[] nums) {
		int count = 0;
		for (int num : nums) {
			if (isEvenDigits(num)) {
				count++;
			}
		}
		return count;
	}

	public static boolean isEvenDigits(int num) {

		// if the number is negative, convert it into positive number
		if (num < 0) {
			num *= -1;
		}

		int count = 0;
		while (num > 0) {
			count++;
			num /= 10;
		}
		return count % 2 == 0;
	}

	// To count the digits
	public static int digits(int num) {

		// if the number is negative, convert it into positive number
		if (num < 0) {
			num *= -1;
		}

		// If the number is 0, then return 1, because 0 has 1 digit.
		if (num == 0) {
			return 1;
		}

		int count = 0;
		while (num > 0) {
			count++;
			num /= 10;
		}
		return count;
	}

	// Optimised Solutions
	public static int digits2(int num) {

		// if the number is negative, convert it into positive number
		if (num < 0) {
			num *= -1;
		}
		
		return (int) (Math.log10(num) + 1);
	}

}
