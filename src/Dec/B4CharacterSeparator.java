package Dec;

public class B4CharacterSeparator {
	public static void main(String[] args) {
		String str = "SDFA3jdjdn3765678#$%^#";
		charSeprator(str);
	}
	
	public static void charSeprator(String str) {
		String lowerCase="";
		String upperCase="";
		String numbers="";
		String specialCharacter="";
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z') {
				lowerCase+=ch;
			}else if(ch>='A' && ch<='Z') {
				upperCase+=ch;
			}else if(ch>='0' && ch<='9') {
				numbers+=ch;
			}else {
				specialCharacter+=ch;
			}
		}
		System.out.println("LowerCase : "+lowerCase);
		System.out.println("UpperCase : "+upperCase);
		System.out.println("Numbers : "+numbers);
		System.out.println("Special Charater : "+specialCharacter);
	}

}
