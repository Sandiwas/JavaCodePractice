package nov;

import java.util.LinkedHashSet;
import java.util.Set;

public class H1RemoveDuplicataeCharUsingSet {
	public static void main(String[] args) {
		String str = "Auto mation";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		str=removeDuplicareCharInString(str);
		System.out.println(str);
	}

	public static String removeDuplicareCharInString(String str) {

		Set<Character> mySet = new LinkedHashSet<Character>();
		char[] arr = str.toCharArray();
		for (char ch : arr) {
			mySet.add(ch);
		}
		StringBuffer sb = new StringBuffer();

		for (char ch : mySet) {
			sb.append(ch);
		}
		return sb.toString();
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
