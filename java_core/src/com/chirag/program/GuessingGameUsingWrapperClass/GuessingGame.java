package com.chirag.program.GuessingGameUsingWrapperClass;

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

			Integer wnumber = new Integer(number);   //Using Wrapper classes both
			Integer wrnumber = new Integer(rnumber);
			
						
			if (wnumber.equals(wrnumber)) {
				System.out.println("Voila! Correct guess.");

			} else if (wnumber > wrnumber) {
				System.out.println("Oops!..This is Too High ...");
				playAgain();
			} else if (wnumber < wrnumber) {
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

