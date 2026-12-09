package nov;

public class G1DuplicateCharacterInStringFor {
	public static void main(String[] args) {
		String str = "Auto mation";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		findduplicareChar(str);
	}

	public static void findduplicareChar(String str) {
		char[] arr = str.toCharArray();

		for (int i = 0; i < arr.length; i++) {
			int count = 1;
			if (arr[i] == '0') {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					arr[j] = '0';
				}
			}
			if (arr[i] != '0' && count > 1) {
				System.out.println(arr[i] + " = " + count);
			}
		}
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
