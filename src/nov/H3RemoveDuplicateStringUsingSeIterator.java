package nov;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class H3RemoveDuplicateStringUsingSeIterator {
	public static void main(String[] args) {
		String str = "Progra mming";
		str = removeSpaceAndMakeLowerCase(str);
		System.out.println(str);
		str=removeDuplicatechar(str);
		System.out.println(str);
	}

	public static String removeDuplicatechar(String str) {
		char[] arr = str.toCharArray();
		Set<Character> mySet = new LinkedHashSet<Character>();
		for (char ele : arr) {
			mySet.add(ele);
		}
		String result = "";
		Iterator<Character> itr = mySet.iterator();
		while (itr.hasNext()) {
			char ch = itr.next();
			result+=ch;
		}
		return result;
	}

	public static String removeSpaceAndMakeLowerCase(String str) {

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
