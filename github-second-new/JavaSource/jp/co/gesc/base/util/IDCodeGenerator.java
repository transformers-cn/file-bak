package jp.co.gesc.base.util;
public class IDCodeGenerator {

	final static char[] digits = { '0', '1', '2', '3', '4', '5', '6', '7', '8',
			'9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
			'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };

	/**
	 * 
	 *
	 * @param i
	 *            
	 * @param system
	 *            
	 * @return 
	 */
	public String numericToString(int i, int system) {
		long num = 0;
		if (i < 0) {
			num = ((long) 2 * 0x7fffffff) + i + 2;
		} else {
			num = i;
		}
		char[] buf = new char[36];
		int charPos = 36;
		while ((num / system) > 0) {
			buf[--charPos] = digits[(int) (num % system)];
			num /= system;
		}
		buf[--charPos] = digits[(int) (num % system)];
		return new String(buf, charPos, (36 - charPos));
	}

	/**
	 * 
	 *
	 * @param s
	 *            
	 * @param system
	 *            
	 * @return
	 */
	public int stringToNumeric(String s, int system) {
		char[] buf = new char[s.length()];
		s.getChars(0, s.length(), buf, 0);
		long num = 0;
		for (int i = 0; i < buf.length; i++) {
			for (int j = 0; j < digits.length; j++) {
				if (digits[j] == buf[i]) {
					num += j * Math.pow(system, buf.length - i - 1);
					break;
				}
			}
		}
		return (int) num;
	}

	public static void main(String[] args) {
		IDCodeGenerator de = new IDCodeGenerator();
		
		// ‚±‚ê‚ÅID‚ð¶¬‚·‚é
		for (int i = 0; i < 46656; i++) {
			System.out.print(i);	
			System.out.print(":");	
			System.out.println(de.numericToString(i, 36));	
		}
		
//		System.out.println(de.stringToNumeric("ZZZ", 36));	
		
	}
}
