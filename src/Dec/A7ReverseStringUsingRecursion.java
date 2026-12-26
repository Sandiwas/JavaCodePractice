package Dec;

public class A7ReverseStringUsingRecursion {
	public static void main(String[] args) {
		String str = "Autoamtion";
		str = removeSpaceMakeLowerCase(str);
		str = reverseString(str);
		System.out.println(str);
	}

	public static String reverseString(String str) {
		if (str.length() == 0) {
			return str;
		}
		return reverseString(str.substring(1)) + str.charAt(0);
	}

	public static String removeSpaceMakeLowerCase(String str) {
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
