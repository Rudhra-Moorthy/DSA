package Sorting_Examples;

import java.util.ArrayList;
import java.util.List;

public class MissingAllNumbers {

	public static void main(String[] args) {

		int[] arr = { 4, 3, 3, 7, 8, 1, 2, 3 };
		List<Integer> list = findAllMissingNumbers(arr);
		System.out.println(list);

	}

	private static List<Integer> findAllMissingNumbers(int[] arr) {

		List<Integer> result = new ArrayList<>();

		// sort
		int i = 0;
		while (i < arr.length) {
			int correct = arr[i] - 1;
			if (arr[i] != arr[correct]) {
				swap(arr, i, correct);
			} else {
				i++;
			}
		}

		for(int index = 0; index < arr.length; index++) {
			if(arr[index] != index + 1) {
				result.add(index + 1);
			}
		}
		
		return result;
	}

	private static void swap(int[] arr, int i, int correct) {

		int temp = arr[i];
		arr[i] = arr[correct];
		arr[correct] = temp;

	}

}
