package Dec;

public class B2SubstringMethod {
	public static void main(String[] args) {
		String str = "Automation";
		str=removeSpaceMakeUpperCase(str);
		System.out.println(str);
		subString(str, 0, 4);
		

	}

	public static void subString(String str, int start, int end) {
		if (str == null || str.length() == 0) {
			throw new NullPointerException("Given input Null or empty");
		}
		if (start < 0 || start > end || end > str.length()) {
			throw new StringIndexOutOfBoundsException("Invalid Indexes");
		}
		String result = "";
		for (int i = start; i < end; i++) {
			result += str.charAt(i);
		}
		System.out.println(result);
	}

	public static String removeSpaceMakeUpperCase(String str) {
		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {
				if (ch >= 'a' && ch <= 'z') {
					ch = (char) (ch - 32);
				}
				lowerCase += ch;
			}
		}
		return lowerCase;
	}

}
