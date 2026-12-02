package nov;

import java.util.LinkedHashSet;
import java.util.Set;

public class F6DuplicateCharInUsingSet {
	public static void main(String[] args) {
		String str = "Program  ming";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		findDuplicateChar(str);
	}

	public static void findDuplicateChar(String str) {

		Set<Character> mySet = new LinkedHashSet<Character>();
		char[] arr = str.toCharArray();
		for (char ele : arr) {
			if (!mySet.add(ele)) {
				System.out.print(ele+" ");
			}
		}
		System.out.println("\n"+mySet);

	}

	public static String removeSpaceMakeLowerCase(String str) {
		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {

				if (ch >= 'A' && ch <= 'Z') {
					ch = (char) (ch + 32);
				}
				lowerCase += ch;
			}
		}
		return lowerCase;
	}
}
