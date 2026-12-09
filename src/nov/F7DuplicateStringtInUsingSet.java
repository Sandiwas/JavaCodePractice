package nov;

import java.util.LinkedHashSet;
import java.util.Set;

public class F7DuplicateStringtInUsingSet {
	public static void main(String[] args) {
		String str = "I am learning Learning java java";
		str = makeLoaerCase(str);
		System.out.println(str);
		findDuplicateString(str);
	}

	public static void findDuplicateString(String str) {
		Set<String> mySet = new LinkedHashSet<String>();
		String[] arr = str.split(" ");
		for (String ele : arr) {
			if (!mySet.add(ele)) {
				System.out.print(ele + " ");
			}
		}
		System.out.println("\n" + mySet);
	}

	public static String makeLoaerCase(String str) {

		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				ch = (char) (ch + 32);
			}
			lowerCase += ch;
		}
		return lowerCase;
	}
}
