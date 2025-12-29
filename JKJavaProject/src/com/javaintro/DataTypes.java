package com.javaintro;

// PRIMITIVE DATA TYPES
public class DataTypes {
	static byte a = 100, a1 = 120; // -128 to 127
	static short b = 200, b1 = 220; // -32768 to 32767
	static int c = 400, c1 = 440; // -214783648 to 214783648
	static long d = 235423742764l, d1 = 235423742789l; // –9223372036854775808 to 9223372036854775807

	public static void main(String[] args) {
		System.out.println("******BYTE OPERATIONS******");
		byte d = (byte) (a + a1), e = (byte) (b1 - c), f = (byte) (c * a1), g = (byte) (a / b);
		System.out.println("Adding Byte value= " + d);
		System.out.println("Substraction Byte value= " + e);
		System.out.println("Multiplication Byte value= " + f);
		System.out.println("Division Byte value= " + g);

		System.out.println("******SHORT OPERATIONS******");
		short d1 = (short) (a + b1), e1 = (short) (b - c1), f1 = (short) (c1 * a1), g1 = (short) (c / b1);
		System.out.println("Adding Byte value= " + d1);
		System.out.println("Substraction Byte value= " + e1);
		System.out.println("Multiplication Byte value= " + f1);
		System.out.println("Division Byte value= " + g1);

	}
}
