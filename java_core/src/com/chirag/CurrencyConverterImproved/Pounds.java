package com.chirag.CurrencyConverterImproved;

public class Pounds extends getMoney {

    public void toEuro() {
        System.out.println(getMoney + " Pound = " + getMoney * 1.19 + " Eurons ");
    }

    public void toDollar() {
        System.out.println(getMoney + " Pound = " + getMoney * 1.24 + " Dollar ");
    }

    public void toRupee() {
        System.out.println(getMoney + " Pound = " + getMoney * 84.16 + " Ruppes ");
    }

    public void toPound() {
        System.out.println(getMoney + " Pound = " + getMoney + " Pounds ");
    }


    public static void main(String[] args) {
        Pounds objPound = new Pounds();
    }

}
