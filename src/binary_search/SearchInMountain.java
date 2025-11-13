package binary_search;

public class SearchInMountain {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 3, 1 };
		int target = 3;

		MountainArrayImpl montainArrayImpl = new MountainArrayImpl(arr);

		int result = searchInMountain(montainArrayImpl, target);
		System.out.println(result);

	}

	private static int searchInMountain(MountainArray mountainArr, int target) {

		int peek = peekInMountain(mountainArr);
		int firstTry = orderAgnosticSearch(mountainArr, target, 0, peek);
		if (firstTry != -1) {
			return firstTry;
		}

		return orderAgnosticSearch(mountainArr, target, peek + 1, mountainArr.length() - 1);
	}

	private static int orderAgnosticSearch(MountainArray mountainArr, int target, int start, int end) {

		boolean isAsc = mountainArr.get(start) < mountainArr.get(end);

		while (start <= end) {

			int mid = start + (end - start) / 2;

			if (target == mountainArr.get(mid)) {
				return mid;
			}

			if (isAsc) {
				if (target < mountainArr.get(mid)) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}
			}

			else {
				if (target > mountainArr.get(mid)) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}
			}

		}
		return -1;
	}

	private static int peekInMountain(MountainArray mountainArr) {

		int start = 0;
		int end = mountainArr.length() - 1;

		while (start < end) {
			int mid = start + (end - start) / 2;

			if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
				end = mid;
			}
			if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
				start = mid + 1;
			}
		}

		return start;
	}

}
