package Dec;

public class A8AnagramString {
	public static void main(String[] args) {
		String str1 = "heart";
		String str2 = "earth";
		str1 = removeSpaceMakeLower(str1);
		str2 = removeSpaceMakeLower(str2);
		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();
		sort(arr1);
		sort(arr2);
		isAnagarmString(arr1, arr2);

	}

	public static void isAnagarmString(char[] arr1, char[] arr2) {
		if (isEqual(arr1, arr2)) {
			System.out.println("Given string is Anagarm");
		} else {
			System.out.println("Given String is not Anagarm");
		}
	}

	public static boolean isEqual(char[] arr1, char[] arr2) {
		if (arr1.length != arr2.length) {
			return false;
		}
		for (int i = 0; i < arr1.length; i++) {
			if (arr1[i] != arr2[i]) {
				return false;
			}
		}
		return true;
	}

	public static void sort(char[] arr) {
		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					char temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
	}

	public static String removeSpaceMakeLower(String str) {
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
