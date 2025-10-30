package com.chirag.CurrencyConverterImproved;

import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        int selectCurrencyFrom, convertCurrencyTo;

        Scanner userinfo = new Scanner(System.in);
        do {
            System.out.println("Select Currency   : \n 1. Euros \n 2. Dollars \n 3. Rupees \n 4. Poundes ");
            System.out.print("Convert From : ");
            selectCurrencyFrom = userinfo.nextInt();

            if (selectCurrencyFrom > 4 || selectCurrencyFrom <= 0) {
                System.out.println("Invalid Input");
                continue;

            }

            System.out.print("Convert to : ");
            convertCurrencyTo = userinfo.nextInt();

            if (convertCurrencyTo > 4 || convertCurrencyTo <= 0) {
                System.out.println("Invalid Input");
                continue;

            }

            if (selectCurrencyFrom == 1) {
                Euroto objEuro = new Euroto();
                switch (convertCurrencyTo) {
                    case 1:
                        objEuro.toEuro();
                        break;
                    case 2:
                        objEuro.toDollar();
                        break;
                    case 3:
                        objEuro.toRupee();
                        break;
                    case 4:
                        objEuro.toPound();
                        break;
                }

            }

            if (selectCurrencyFrom == 2) {
                Dollar objDollar = new Dollar();
                switch (convertCurrencyTo) {
                    case 1:
                        objDollar.toEuro();
                        break;
                    case 2:
                        objDollar.toDollar();
                        break;
                    case 3:
                        objDollar.toRupee();
                        break;
                    case 4:
                        objDollar.toPound();
                        break;
                }

            }

            if (selectCurrencyFrom == 3) {
                Ruppes objRupees = new Ruppes();
                switch (convertCurrencyTo) {
                    case 1:
                        objRupees.toEuro();
                        break;
                    case 2:
                        objRupees.toDollar();
                        break;
                    case 3:
                        objRupees.toRupee();
                        break;
                    case 4:
                        objRupees.toPound();
                        break;
                }

            }


            if (selectCurrencyFrom == 4) {
                Pounds objPound = new Pounds();
                switch (convertCurrencyTo) {
                    case 1:
                        objPound.toEuro();
                        break;
                    case 2:
                        objPound.toDollar();
                        break;
                    case 3:
                        objPound.toRupee();
                        break;
                    case 4:
                        objPound.toPound();
                        break;
                }

            }


        } while (selectCurrencyFrom < 4);

    }
}
