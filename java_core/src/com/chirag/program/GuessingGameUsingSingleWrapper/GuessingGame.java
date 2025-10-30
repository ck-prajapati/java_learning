package com.chirag.program.GuessingGameUsingSingleWrapper;

import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

	Scanner input = new Scanner(System.in);

	// Ask Retry or Not
	public void playAgain() {
		System.out.println("Are you want to retry(0 for no/1 for yes) ?");
		int op = input.nextInt();
		if (op == 0) {
			System.exit(0);
		} else {
			play();
		}

	}

	// Guess Number
	public void play() {
		int number, rnumber;

		Random random = new Random();

		
		rnumber = random.nextInt(99);
		System.out.println(rnumber);
		System.out.print("Enter the Guess Number : ");
		number = input.nextInt();

		Integer wnumber = new Integer(number); // using one primitive and one wrapper

		if (wnumber == rnumber) {
			System.out.println("Voila! Correct guess.");

		} else if (wnumber > rnumber) {
			System.out.println("Oops!..This is Too High ...");
			playAgain();
		} else {
			System.out.println("Oops!..This is Too Small ...");
			playAgain();
		}

	}

	// Call method
	public static void main(String[] args) {

		GuessingGame objGuess = new GuessingGame();

		objGuess.play();

	}

}
