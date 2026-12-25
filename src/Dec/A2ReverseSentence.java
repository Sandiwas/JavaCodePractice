package Dec;

public class A2ReverseSentence {
	public static void main(String[] args) {
		String str = "Automation is Fun";
		str = makeLowerCase(str);
		System.out.println(str);
		str = reverseString(str);
		System.out.print(str);
	}

	public static String reverseString(String str) {
		String result = "";
		String[] arr = str.split(" ");
		for (int i = arr.length - 1; i >= 0; i--) {
			result += arr[i] + " ";
		}
		return result;

	}

	public static String makeLowerCase(String str) {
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
