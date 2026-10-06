// https://github.com/dmvdavydov/CompPract_1bach/issues/5
public class task_23_09_26 {
	public static void main(String[] args) {

		String str = "Lorem ipsum";
		String substr = "ipsum";
		int start = 6;
		int end = 11;
		char ch = 'o';
		char newCh = '0';

		System.out.println("Строка: \"" + str + "\"");
		System.out.println("Подстрока: \"" + substr + "\"");
		System.out.println();

		// палиндром
		String pal = "abc 123 321 cba";
		System.out.println("палиндром ли \"" + pal + "\"");
		System.out.println("мой метод: " + isPalindrome(pal));
		// встроенного метода нет, поэтому сравнивать не с чем
		System.out.println();

		// contains
		System.out.println("входит ли подстрока \"" + substr + "\" в строку \"" + str + "\":");
		System.out.println("мой метод: " + myContains(str, substr));
		System.out.println("встроенный: " + str.contains(substr));
		System.out.println();

		// substring
		System.out.println("подстрока с " + start + " до " + end + ":");
		System.out.println("мой метод: \"" + subStr(str, start, end) + "\"");
		System.out.println("встроенный: \"" + str.substring(start, end) + "\"");
		System.out.println();

		// первое слово
		System.out.println("первое слово строки:");
		System.out.println("мой метод: \"" + firstWord(str) + "\"");
		System.out.println("встроенный: \"" + str.substring(0, str.indexOf(' ')) + "\"");
		System.out.println();

		// replace
		System.out.println("замена '" + ch + "' на '" + newCh + "':");
		System.out.println("мой метод: \"" + myReplace(str, ch, newCh) + "\"");
		System.out.println("встроенный: \"" + str.replace(ch, newCh) + "\"");

	}


	public static boolean isPalindrome(String n) {
		for (int i = 0, j = n.length() - 1; i < j; i++, j--) { // REMARK: это, конечно, красиво, но зачастую такие конструкции усложнят читаемость кода и излишние.
			if (n.charAt(i) != n.charAt(j)) return false;
		}
		return true;
	}


	public static boolean myContains(String str, String substr) {
		int strLen = str.length();
		int subLen = substr.length();

		if (subLen == 0) return true;
		if (subLen > strLen) return false;

		char firstChar = substr.charAt(0); // будем начинать сравнивать когда первый символ подстроки совпадает
		int  maxPos = strLen - subLen;

		for (int pos = str.indexOf(firstChar); pos != -1 && pos <= maxPos; pos = str.indexOf(firstChar, pos + 1)) {
			// REMARK: использование встроенных функций в частности для инициализации pos, не очень хорошо, можно посмотреть код indexOf
			// чтобы увидеть, что происходит под капотом https://github.com/AdoptOpenJDK/openjdk-jdk11/blob/master/src/java.base/share/classes/java/lang/StringLatin1.java#L233
			int offset = 1; // первый сивол уже совпал поэтому начинаем со второго
			while (offset < subLen && substr.charAt(offset) == str.charAt(pos + offset)) {
				offset++;
			}
			if (offset == subLen) return true;
		}
		return false;
	}


	public static String subStr(String str, int start, int end) {
		String sub = "";
		for (int i = start; i < end; i++) {
			sub += str.charAt(i);
		}
		return sub;
	}


	public static String firstWord(String str) {
		// я не совсем понял почему нельзя просто по аналогии со встроенным методом сделать так: // REMARK: можно, но см. выше про indexOf()
		// if (str.indexOf(" ")!=-1) return subStr(str, 0, str.indexOf(" "));
		// else return str;
		// на всякий случай написал ещё олин вариант
		String word = "";
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == ' ') return word;
			else word += str.charAt(i);
		}
		return word;
	}


	public static String myReplace(String str, char ch, char newCh) {
		String newStr = "";
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == ch) newStr += newCh;
			else newStr += str.charAt(i);
		}
		return newStr;
	}
}
