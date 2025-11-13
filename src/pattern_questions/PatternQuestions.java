package pattern_questions;

public class PatternQuestions {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("Pattern: 1\n");
		pattern1(5);
		System.out.println("\nPattern: 2\n");
		pattern2(5);
		System.out.println("\nPattern: 3\n");
		pattern3(5);
		System.out.println("\nPattern: 4\n");
		pattern4(5);
		System.out.println("\nPattern: 5\n");
		pattern5(5);
		
		
	}
	
	private static void pattern5(int n) throws InterruptedException {
		
		for(int row = 1; row <= 2 * n - 1; row++) {
			int totalColsInRow = row >= n ? 2 * n - row: row;
			for(int col = 1; col <= totalColsInRow; col++) {
				System.out.print("* ");
				Thread.sleep(2000);
			}
			System.out.println(); 
		}
		
	}

	private static void pattern4(int n) {
		for(int row = 1; row <= n; row++) {
			for(int col = 1; col <= row; col++) {
				System.out.print(col + " ");
			}
			System.out.println();
		}
	}

	private static void pattern3(int n) {
		
		for(int row = 1; row <= n; row++) {
			for(int col = 1; col <= n - row + 1 ; col++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}

	public static void pattern2(int n) throws InterruptedException {
		for(int row = 1; row <= n; row++) {
			for(int col = 1; col <= row; col++) {
				System.out.print("* ");
				Thread.sleep(1000);
			}
			System.out.println();
		}
	}

	public static void pattern1(int n) {
		for(int row = 1; row <= n; row++) {
			for(int col = 1; col <= n; col++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
