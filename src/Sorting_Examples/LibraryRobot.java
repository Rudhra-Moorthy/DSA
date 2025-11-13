package Sorting_Examples;

import java.util.Arrays;

// 2. Insertion Sort

public class LibraryRobot {

	public static void main(String[] args) {

		String[] books = { "Algorithms", "Data Structures", "Machine Learning", "Operating System",
				"Programming in Java" };
		String[] newBooks = { "Cloud Computing", "Artificial Intelligence", "Database Systems" };

		String[] shelf = sort(books, newBooks);
		Arrays.stream(shelf).forEach(System.out::println);

	}

	private static String[] sort(String[] books, String[] newBooks) {

		String[] shelf = new String[books.length + newBooks.length];

		// copy old bookd into a shelf
		for (int i = 0; i < books.length; i++) {
			shelf[i] = books[i];
		}

		int n = books.length;

		// Insert the new book one by one and usinf insertion sort logic
		for (String newBook : newBooks) {
			shelf[n] = newBook; // Add the new book to the shelf
			n++;

			// Insertion logic to sort on the parallel list
			for (int i = 1; i < n; i++) {
				String key = shelf[i];
				int j = i - 1;

				while (j >= 0 && shelf[j].compareToIgnoreCase(key) > 0) {
					shelf[j + 1] = shelf[j];
					j -= 1;
				}
				shelf[j + 1] = key;
			}
		}

		return shelf;
	}

}
