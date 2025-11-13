package binary_search;

/* 
 * Return the smallest character in letters that is lexicographically greater than target. 
 * If such a character does not exist, return the first character in letters.
 * 
 * */

public class SmallestLetter {

	public static void main(String[] args) {

		char[] letters = { 'c', 'f', 'j' };
		char target = 'z';
		
		char result = nextGreatestLetter(letters, target);
		
		System.out.println("The Next Greatest Element of " + target + ": " + result);

	}

	private static char nextGreatestLetter(char[] letters, char target) {
		
		int start = 0;
		int end = letters.length - 1;
		
		while(start <= end) {
			int mid = start + (end - start) / 2;
			
			if(letters[mid] < target) {
				start = mid + 1;
			}
			else {
				end = mid - 1;
			}
		}
		
		return letters[start % letters.length];
	}

}
