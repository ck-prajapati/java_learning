package com.chirag.core;

import java.util.Scanner;

public class CurrencyConverter {

    Scanner scMoney = new Scanner(System.in);
    double getMoney;

    public void get() {
        System.out.print("Convert How many ?");
        getMoney = scMoney.nextDouble();
    }

    public void euro(int convertTo) {

        get();
        // can be done using switch-case
        switch (convertTo) {
            case 1:
                System.out.println(getMoney + " Eurons = " + getMoney + " Eurons ");
                break;
            case 2:
                System.out.println(getMoney + " Eurons = " + getMoney * 1.04 + " Dollar ");
                break;
            case 3:
                System.out.println(getMoney + " Eurons = " + getMoney * 70.59 + " Ruppes ");
                break;
            case 4:
                System.out.println(getMoney + " Eurons = " + getMoney * 0.84 + " Pounds ");
                break;
        }
    }

    public void dollar(int convertTo) {

        get();
        switch (convertTo) {
            case 1:

                System.out.println(getMoney + " Dollar = " + getMoney * 0.96 + " Eurons ");
                break;
            case 2:
                System.out.println(getMoney + " Dollar = " + getMoney + " Dollar ");
                break;
            case 3:
                System.out.println(getMoney + " Dollar = " + getMoney * 67.99 + " Ruppes ");
                break;
            case 4:
                System.out.println(getMoney + " Dollar = " + getMoney * 0.81 + " Pounds ");
                break;
        }
    }

    public void ruppes(int convertTo) {

        get();
        switch (convertTo) {
            case 1:

                System.out.println(getMoney + " Ruppes = " + getMoney * 0.014 + " Eurons ");
                break;
            case 2:
                System.out.println(getMoney + " Ruppes = " + getMoney * 0.015 + " Dollar ");
                break;
            case 3:
                System.out.println(getMoney + " Ruppes = " + getMoney + " Ruppes ");
                break;
            case 4:
                System.out.println(getMoney + " Ruppes = " + getMoney * 0.012 + " Pounds ");
                break;
        }
    }

    public void pound(int convertTo) {

        get();
        switch (convertTo) {
            case 1:

                System.out.println(getMoney + " Pound = " + getMoney * 1.19 + " Eurons ");
                break;
            case 2:
                System.out.println(getMoney + " Pound = " + getMoney * 1.24 + " Dollar ");
                break;
            case 3:
                System.out.println(getMoney + " Pound = " + getMoney * 84.16 + " Ruppes ");
                break;
            case 4:
                System.out.println(getMoney + " Pound = " + getMoney + " Pounds ");
                break;
        }
    }

    public static void main(String[] args) {
        int selectCurrencyFrom, convertCurrencyTo;
        CurrencyConverter cc = new CurrencyConverter();

        Scanner userinput = new Scanner(System.in);
        while (true) {
            System.out.println("Convert : \n 1. Euros \n 2. Dollars \n 3.Rupees \n 4. Poundes ");
            System.out.print("Convert From : ");
            selectCurrencyFrom = userinput.nextInt();

            if (selectCurrencyFrom > 4 || selectCurrencyFrom <= 0) {
                System.out.println("Invalid Input");
                continue;
            }

            System.out.print("Convert to : ");
            convertCurrencyTo = userinput.nextInt();

            if (convertCurrencyTo > 4 || convertCurrencyTo <= 0) {
                System.out.println("Invalid Input");
                continue;
            }

            if (selectCurrencyFrom == 1) {
                cc.euro(convertCurrencyTo);
            } else if (selectCurrencyFrom == 2) {
                cc.dollar(convertCurrencyTo);
            } else if (selectCurrencyFrom == 3) {
                cc.ruppes(convertCurrencyTo);
            } else if (selectCurrencyFrom == 4) {
                cc.pound(convertCurrencyTo);
            } else {
                continue;
            }
        }

    }

}
