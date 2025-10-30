package com.chirag.CurrencyConverterImproved;

public class Dollar extends getMoney {
    public void toEuro() {
        System.out.println(getMoney + " Dollar = " + getMoney * 0.96 + " Eurons ");
    }

    public void toDollar() {

        System.out.println(getMoney + " Dollar = " + getMoney + " Dollar ");

    }

    public void toRupee() {
        System.out.println(getMoney + " Dollar = " + getMoney * 67.99 + " Ruppes ");
    }

    public void toPound() {
        System.out.println(getMoney + " Dollar = " + getMoney * 0.81 + " Pounds ");
    }

    public void main(String args[]) {
        Dollar objDollar = new Dollar();
    }

}
