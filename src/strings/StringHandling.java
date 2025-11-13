package strings;
import java.util.Scanner;

public class StringHandling {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		System.out.println("Reversed string: " + reverseCharacters(str));
		sc.close();

	}

	private static String reverseCharacters(String str) {

		char[] arr = str.trim().toLowerCase().toCharArray();
		int left = 0;
		int right = arr.length - 1;

		// check whether left pointer points the letter or not
		while (left < right) {

			if (left < right && !Character.isLetter(arr[left])) {
				left++;
			}

			else if (left < right && !Character.isLetter(arr[right])) {
				right--;
			}

			else {
				char temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right--;
			}

		}

		return new String(arr);
	}

}
