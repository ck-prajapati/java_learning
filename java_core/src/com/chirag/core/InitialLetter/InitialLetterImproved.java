package com.chirag.core.InitialLetter;

import java.util.Scanner;

public class InitialLetterImproved {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userInput;
        char[] ch = null;

        System.out.println("Enter A String :");
        userInput = sc.nextLine();
        int len = userInput.length();

        userInput.getChars(0, len, ch, 0);
    }

}
