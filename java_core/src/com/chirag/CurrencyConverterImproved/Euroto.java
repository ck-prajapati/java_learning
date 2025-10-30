package com.chirag.CurrencyConverterImproved;

public class Euroto extends getMoney {

    public void toEuro() {
        System.out.println(getMoney + " Eurons = " + getMoney + " Eurons ");
    }

    public void toDollar() {
        System.out.println(getMoney + " Eurons = " + getMoney * 1.04 + " Dollar ");
    }

    public void toRupee() {
        System.out.println(getMoney + " Eurons = " + getMoney * 70.59 + " Ruppes ");
    }

    public void toPound() {
        System.out.println(getMoney + " Eurons = " + getMoney * 0.84 + " Pounds ");
    }

    public void main(String[] args) {
        Euroto objEuro = new Euroto();
    }

}
