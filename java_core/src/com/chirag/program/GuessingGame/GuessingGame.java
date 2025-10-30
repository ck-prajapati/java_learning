package com.chirag.program.GuessingGame;

import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

	// Get Number From User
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
//Use Wrapper classes. both
		// one primitive and one wrapper
		
		//Autoboxing and reference
		rnumber = random.nextInt(99);
		System.out.println(rnumber);
		System.out.print("Enter the Guess Number : ");
		number = input.nextInt();

		if (number == rnumber) {
			System.out.println("Voila! Correct guess.");

		} else if (number > rnumber) {
			System.out.println("Oops!..This is Too High ...");
			playAgain();
		} else if (number < rnumber) {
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
