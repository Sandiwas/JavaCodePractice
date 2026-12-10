package nov;

import java.util.ArrayList;

public class H2RemoveDuplicataeCharUsingArrayList {
	public static void main(String[] args) {
		String str = "Program  ming";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		str = removeDuplicateCharUsingArrayList(str);
		System.out.println(str);
	}

	public static String removeDuplicateCharUsingArrayList(String str) {
		char[] arr = str.toCharArray();
		ArrayList<Character> list = new ArrayList<Character>();
		for (char ch : arr) {
			if (!list.contains(ch)) {
				list.add(ch);
			}
		}
		StringBuffer sb = new StringBuffer();
		for (char ch : list) {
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
				lowerCase = lowerCase + ch;
			}
		}
		return lowerCase;
	}
}
