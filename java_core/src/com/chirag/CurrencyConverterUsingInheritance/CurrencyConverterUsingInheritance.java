package com.chirag.CurrencyConverterUsingInheritance;

import java.util.Scanner;

public class CurrencyConverterUsingInheritance {
    int currencyFrom, currencyTo;
    Scanner objInput = new Scanner(System.in);

    public void checkInput(int option) {
        if (option > 4 || option < 0) {
            System.out.println("Sorry ! You have Wrong Input entered...");
            Information();
        }

    }

    public void Information() {

        System.out.println("==========Currency==========");
        System.out.println(" 1 Euro");
        System.out.println(" 2 Dollar");
        System.out.println(" 3 Rupees");
        System.out.println(" 4 Pounds");
        System.out.println("=============================");

        System.out.print("Convert Currency From :  ");
        currencyFrom = objInput.nextInt();
        checkInput(currencyFrom);
        System.out.print("Convert Currency To :  ");
        currencyTo = objInput.nextInt();
        checkInput(currencyTo);

        switch (currencyFrom) {
            case 1:
                Euro objOfEuro = new Euro();
                objOfEuro.Euro(currencyTo);
                break;
            case 2:
                Dollar objofDollar = new Dollar();
                objofDollar.Dollar(currencyTo);
                break;
            case 3:
                Rupees objofRupees = new Rupees();
                objofRupees.Rupees(currencyTo);
                break;

            case 4:
                Pounds objofPounds = new Pounds();
                objofPounds.Pounds(currencyTo);
                break;
        }

    }

    public static void main(String[] args) {
        CurrencyConverterUsingInheritance objCurrency = new CurrencyConverterUsingInheritance();
        objCurrency.Information();
    }

}
