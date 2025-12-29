package com.javaintro;

public class ASCIIKeyword {

	public static void main(String[] args) {
		char a = 'A';
		int b = a;
		for (b = (char) b; b <= 'Z'; b++) {
			System.out.println("Ascii Values= " + b);
		}
	}

}
