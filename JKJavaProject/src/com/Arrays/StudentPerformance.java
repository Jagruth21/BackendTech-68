package com.Arrays;

import java.util.Scanner;

public class StudentPerformance {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Excellent	->	(90-100)");
		System.out.println("Very Good	->	(75-89)");
		System.out.println("Good		->	(50-74)");
		System.out.println("Needs Improvement ->	(<50) ");
		System.out.print("Enter number of students: ");
		int n = sc.nextInt();
		int[] marks = new int[n];
		int sum = 0;
		for (int i = 0; i < n; i++) {
			while (true) {
				System.out.print("Enter marks of student " + (i + 1) + ": ");
				marks[i] = sc.nextInt();
				if (marks[i] >= 0 && marks[i] <= 100) {
					sum += marks[i];
					break; 
				} else {
					System.out.println("Invalid marks! Please enter marks between 0 and 100.");
				}
			}
		}

		System.out.println("\nAll Student Marks:"); 
		for (int m : marks) { // For-Each Loop
			System.out.print(m + " ");
		}
		int highest = marks[0]; 
		int lowest = marks[0];
		double average = (double) sum / n;
		for (int i = 1; i < n; i++) {
			if (marks[i] > highest)
				highest = marks[i];
			if (marks[i] < lowest)
				lowest = marks[i];
		}
		System.out.println("\nHighest Marks: " + highest);
		System.out.println("Lowest Marks: " + lowest);
		System.out.println("Average Marks: " + average);

		int excellent = 0, veryGood = 0, good = 0, needsImprovement = 0;
		for (int m : marks) {
			if (m >= 90)
				excellent++;
			else if (m >= 75)
				veryGood++;
			else if (m >= 50)
				good++;
			else
				needsImprovement++;
		}
		System.out.println("\nExcellent Students: "+excellent);
		System.out.println("VeryGood Students: "+veryGood);
		System.out.println("Good Students: "+good);
		System.out.println("NeedsImprovement Students: "+needsImprovement);

		System.out.println("\nMarks Above Average:");
		for (int m : marks) {
			if (m > average)
				System.out.print(m + " ");
		}

		System.out.println("\nMarks in Reverse Order:");
		for (int i = marks.length - 1; i >= 0; i--) {
		    System.out.print(marks[i] + " ");
		}

		sc.close();
	}
}
