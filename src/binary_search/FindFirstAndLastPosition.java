package binary_search;

import java.util.Arrays;

public class FindFirstAndLastPosition {

	public static void main(String[] args) {

		int[] nums = { 5, 7, 7, 8, 8, 10 };
		@SuppressWarnings("unused")
		int[] nums1 = {}; // -> [-1, -1]
		int target = 6; // If the target is not found in the search, therefore [-1, -1]

		int[] result = searchRange(nums, target);
		System.out.println(Arrays.toString(result));

	}

	private static int[] searchRange(int[] nums, int target) {

		int[] ans = { -1, -1 };

		int start = search(nums, target, true);
		int end = search(nums, target, false);

		ans[0] = start;
		ans[1] = end;

		return ans;
	}

	private static int search(int[] nums, int target, boolean findFirstIndex) {

		int ans = -1;

		int start = 0;
		int end = nums.length - 1;

		while (start <= end) {

			int mid = start + (end - start) / 2;
			if (target < nums[mid]) {
				end = mid - 1;
			} else if (target > nums[mid]) {
				start = mid + 1;
			} else {
				ans = mid;
				if (findFirstIndex) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}
			}

		}
		return ans;
	}

}
