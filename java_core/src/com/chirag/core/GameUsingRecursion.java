package com.chirag.core;

import java.util.Random;
import java.util.Scanner;

public class GameUsingRecursion {

    private Scanner objScanner;

    public void askRetry() {

        int option;

        System.out.println("Are u want to retry(0 for no/1 for yes) ? ");
        option = objScanner.nextInt();

        if (option == 0) {

            return;

            //System.out.println("Hello");

        } else if (option == 1) {
            game();
        } else {
            System.out.println("Invalid Option");
        }
    }

    public void game() {

        objScanner = new Scanner(System.in);
        int inputNumber;
        int randomNumber = 0;

        Random objrandom = new Random();
        randomNumber = objrandom.nextInt(99);
        System.out.println(randomNumber);
        System.out.print("Enter Guessing Number : ");
        inputNumber = objScanner.nextInt();

        if (inputNumber > randomNumber) {
            System.out.println("Greter Number ");

            askRetry();
        } else if (inputNumber < randomNumber) {
            System.out.println("Less Number ");

            askRetry();
        } else {
            System.out.println("Correct...");
        }

    }

    public static void main(String[] args) {
        GameUsingRecursion objGame = new GameUsingRecursion();
        objGame.game();
    }

}
