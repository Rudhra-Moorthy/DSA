package arrays_theory;

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);

		// Syntax......
		ArrayList<Integer> list = new ArrayList<>(10); // -> Initail Size

		list.add(53);
		list.add(23);
		list.add(546);
		list.add(87);
		list.add(54);
		list.add(89);
		list.add(45);
		list.add(65);

		list.remove(2);
		list.set(0, 99);
		System.out.println(list.contains(82349));
		System.out.println(list);

		// Iterative over list
		for (int i = 0; i < list.size(); i++) {
			System.out.print(list.get(i) + " ");
		}
		System.out.println();

		// multi-dimensional arraylist
		ArrayList<ArrayList<Integer>> mlist = new ArrayList<>(3);

		// First have to initialize the ArrayList
		for (int i = 0; i < 3; i++) {
			mlist.add(new ArrayList<>());
		}

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				mlist.get(i).add(in.nextInt());
			}
		}

		for (int i = 0; i < mlist.size(); i++) {
			System.out.println(mlist.get(i));
		}

		in.close();

	}

}
