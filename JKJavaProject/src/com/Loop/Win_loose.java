package com.Loop;

import java.util.Random;
import java.util.Scanner;

public class Win_loose {

	public static void main(String[] args) {
		Random r = new Random();
		int num = r.nextInt(10);
		System.out.println("RANDOM NUMBER IS:" + num);
		Scanner sc = new Scanner(System.in);
		int turn = 3;
		System.out.println("GUESS THE NUMBER TO WIN THE GAME: ");
		System.out.println("ENTER NUMBERS FROM 0 to 9:");
		while (turn != 0) {
			int a = sc.nextInt();
			if (num != a) {
				turn--;
				if (turn >= 1) {
					System.out.println("YOU ARE NEAR TO IT TRY AGAIN:");
					System.out.println("YOU HAVE " + turn + " MORE CHANCES:");
				} else if (turn == 0) {
					System.out.println("JUST MISSED!!!!YOU LOST THE GAME:");
				}
			} else if (num == a) {
				System.out.println("HURRAY!!!!YOU WON THE GAME:");
			}
		}
		sc.close();
	}
}
