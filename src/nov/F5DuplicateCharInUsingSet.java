package nov;

import java.util.LinkedHashSet;
import java.util.Set;

public class F5DuplicateCharInUsingSet {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 2, 6, 3, 1 };
		findDuplicateElement(arr);
	}

	public static void findDuplicateElement(int[] arr) {
		Set<Integer> mySet = new LinkedHashSet<Integer>();

		for (int ele : arr) {
			if (!mySet.add(ele)) {
				System.out.print(ele + " ");
			}
		}
		System.out.println("\n" + mySet);
	}
}
