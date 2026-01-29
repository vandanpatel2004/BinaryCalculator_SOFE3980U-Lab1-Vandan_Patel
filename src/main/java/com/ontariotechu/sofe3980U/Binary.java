package com.ontariotechu.sofe3980U;

/**
 * Unsigned integer Binary variable
 *
 */
public class Binary
{
	private String number = "0";  // string containing the binary value '0' or '1'

	/**
	 * A constructor that generates a binary object.
	 *
	 * @param number a String of the binary values. It should contain only zeros or ones with any length and order.
	 *               otherwise, the value of "0" will be stored. Trailing zeros will be excluded and empty string
	 *               will be considered as zero.
	 */
	public Binary(String number) {
		if (number == null || number.isEmpty()) {
			this.number = "0";
			return;
		}

		// Validate the binary string (only '0' or '1' allowed)
		for (int i = 0; i < number.length(); i++) {
			char ch = number.charAt(i);
			if (ch != '0' && ch != '1') {
				this.number = "0";
				return;
			}
		}

		// Remove leading zeros
		int beg;
		for (beg = 0; beg < number.length(); beg++) {
			if (number.charAt(beg) != '0') {
				break;
			}
		}

		// If all digits are '0', ensure number is "0"
		this.number = (beg == number.length()) ? "0" : number.substring(beg);

		// If you want to keep the original lab comment:
        /*
        if (this.number.isEmpty()) {
            this.number = "0";
        }
        */
	}

	/**
	 * Return the binary value of the variable
	 *
	 * @return the binary value in a string format.
	 */
	public String getValue()
	{
		return this.number;
	}

	/**
	 * Adding two binary variables. For more information, visit
	 * https://www.wikihow.com/Add-Binary-Numbers
	 *
	 * @param num1 The first addend object
	 * @param num2 The second addend object
	 * @return A binary variable with a value of num1+num2.
	 */
	public static Binary add(Binary num1, Binary num2)
	{
		int ind1 = num1.number.length() - 1;
		int ind2 = num2.number.length() - 1;

		int carry = 0;
		String num3 = "";

		while (ind1 >= 0 || ind2 >= 0 || carry != 0)
		{
			int sum = carry;

			if (ind1 >= 0) {
				sum += (num1.number.charAt(ind1) == '1') ? 1 : 0;
				ind1--;
			}

			if (ind2 >= 0) {
				sum += (num2.number.charAt(ind2) == '1') ? 1 : 0;
				ind2--;
			}

			carry = sum / 2;
			sum = sum % 2;

			num3 = ((sum == 0) ? "0" : "1") + num3;
		}

		return new Binary(num3);
	}

	/**
	 * Bitwise AND of two binary variables.
	 * Aligns bits from the right (LSB). Missing left bits count as 0.
	 */
	public static Binary and(Binary num1, Binary num2)
	{
		String a = num1.number;
		String b = num2.number;

		int i = a.length() - 1;
		int j = b.length() - 1;

		String out = "";

		while (i >= 0 || j >= 0)
		{
			char ca = (i >= 0) ? a.charAt(i) : '0';
			char cb = (j >= 0) ? b.charAt(j) : '0';

			out = ((ca == '1' && cb == '1') ? "1" : "0") + out;

			i--;
			j--;
		}

		return new Binary(out);
	}

	/**
	 * Bitwise OR of two binary variables.
	 * Aligns bits from the right (LSB). Missing left bits count as 0.
	 */
	public static Binary or(Binary num1, Binary num2)
	{
		String a = num1.number;
		String b = num2.number;

		int i = a.length() - 1;
		int j = b.length() - 1;

		String out = "";

		while (i >= 0 || j >= 0)
		{
			char ca = (i >= 0) ? a.charAt(i) : '0';
			char cb = (j >= 0) ? b.charAt(j) : '0';

			out = ((ca == '1' || cb == '1') ? "1" : "0") + out;

			i--;
			j--;
		}

		return new Binary(out);
	}

	/**
	 * Multiply two binary variables (unsigned).
	 * Uses shift-and-add.
	 */
	public static Binary multiply(Binary num1, Binary num2)
	{
		if (num1.number.equals("0") || num2.number.equals("0"))
		{
			return new Binary("0");
		}

		Binary result = new Binary("0");

		String multiplicand = num1.number;
		String multiplier = num2.number;

		for (int k = multiplier.length() - 1, shift = 0; k >= 0; k--, shift++)
		{
			if (multiplier.charAt(k) == '1')
			{
				String shifted = shiftLeft(multiplicand, shift);
				result = Binary.add(result, new Binary(shifted));
			}
		}

		return result;
	}

	private static String shiftLeft(String s, int n)
	{
		if (s.equals("0")) return "0";

		String out = s;
		for (int i = 0; i < n; i++)
		{
			out = out + "0";
		}
		return out;
	}
}
