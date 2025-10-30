package com.chirag.CurrencyConverterImproved;

public class Ruppes extends getMoney {

    public void toEuro() {
        System.out.println(getMoney + " Ruppes = " + getMoney * 0.014 + " Eurons ");
    }

    public void toDollar() {

        System.out.println(getMoney + " Ruppes = " + getMoney * 0.015 + " Dollar ");

    }

    public void toRupee() {
        System.out.println(getMoney + " Ruppes = " + getMoney + " Ruppes ");
    }

    public void toPound() {
        System.out.println(getMoney + " Ruppes = " + getMoney * 0.012 + " Pounds ");
    }


    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Ruppes objRupees = new Ruppes();

    }

}
