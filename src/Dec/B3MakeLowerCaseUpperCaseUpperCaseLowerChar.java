package Dec;

public class B3MakeLowerCaseUpperCaseUpperCaseLowerChar {
	public static void main(String[] args) {
		String str = "SDFA3jdjdn3765678#$%^#";
		str=toggelCase(str);
		System.out.println(str);
	}

	public static String toggelCase(String str) {
		String result = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				result += (char) (ch + 32);
			} else if (ch >= 'a' && ch <= 'z') {
				result += (char) (ch - 32);
			} else {
				result += ch;
			}
		}
		return result;
	}

}
