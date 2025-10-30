/*Write a program to show two ways to concatenate the following two strings together to get the string " Hello, World!":

String hi = "Hello, ";
String mom = "World!";*/

package com.chirag.core;

import java.util.Scanner;

public class ConcatString {

    //Variables
    Scanner input = new Scanner(System.in);
    String firstString, secondString;
    StringBuilder sb = new StringBuilder();

    //Get Input From User
    public static void main(String[] args) {

        ConcatString objConcat = new ConcatString();
        objConcat.inputString();
        objConcat.firstWayToConcat();
        objConcat.secondWayToConcat();
        objConcat.thirdWayToConcat();

    }

    public void inputString() {
        System.out.print("Enter First String : ");
        firstString = input.nextLine();
        System.out.print("Enter Second String : ");
        secondString = input.nextLine();
    }

    public void firstWayToConcat() {
        System.out.println("Output of First Method is : " + firstString + " " + secondString);
    }

    public void secondWayToConcat() {
        System.out.println("Output of Second Method is : " + firstString.concat(secondString));
    }

    public void thirdWayToConcat() {
        System.out.println("Output of third Method is : " + sb.append(firstString).append(" ").append(secondString));
    }

}