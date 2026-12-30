package Dec;

public class A9PalindromeString {
	public static void main(String[] args) {
		String str = "ra Dar";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		isPalindrome(str);
	}

	public static void isPalindrome(String str) {
		if (str.equals(removeSpaceMakeLowerCase(str))) {
			System.out.println("Givem String is Palindrome");
		} else {
			System.out.println("Given string is not Palindrome");
		}

	}

	public static String reverseString(String str) {
		String result = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			result += str.charAt(i);
		}
		return result;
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
