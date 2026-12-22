package nov;

import java.util.LinkedHashSet;
import java.util.Set;

public class E8PairSumEqualsTargetEdgeSet {
	public static void main(String[] args) {
		int[] arr = { 2, 2, 7, 5, 3, 8 };
		int target = 10;
		pairOfSum(arr, target);
	}

	public static void pairOfSum(int[] arr, int target) {

		Set<Integer> mySet = new LinkedHashSet<Integer>();

		for (int i = 0; i < arr.length; i++) {
			int diff = target - arr[i];
			if (mySet.contains(diff)) {
				System.out.println(arr[i] + " + " + diff + "  = " + target);
			}
			mySet.add(arr[i]);

		}
	}
}
