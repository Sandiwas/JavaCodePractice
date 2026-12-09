package nov;

public class H4RemoveDuplicateCharUsingFor {
	public static void main(String[] args) {
		String str = "AutO mation";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		findDuplicateChar(str);
	}

	public static void findDuplicateChar(String str) {
		String result = "";
		char[] arr = str.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == '0') {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					arr[j] = '0';
				}
			}
			if (arr[i] != '0') {
				result = result + arr[i];
			}
		}
		System.out.println(result);

	}

	public static String removeSpaceMakeLowerCase(String str) {
		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {
				if (ch >= 'A' && ch <= 'Z') {
					ch = (char) (ch += 32);
				}
				lowerCase += ch;
			}

		}
		return lowerCase;
	}

}
