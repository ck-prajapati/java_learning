package com.chirag.CustomException;

import java.util.Scanner;

public class CustomException {

    static void validate(int no) throws InvalidAgeException {

        if (no < 18)
            throw new InvalidAgeException("Not eligible for vote ");
        else
            System.out.println("Welcome to vote");

    }

    public static void main(String[] args) {

        try {

            Scanner scanInput = new Scanner(System.in);
            int age;

            System.out.println("Enter Your valid Age for vote : ");
            age = scanInput.nextInt();

            validate(age);


        } catch (Exception e) {
            System.out.println("Custom Exception Occured : " + e);
        }
    }

}
