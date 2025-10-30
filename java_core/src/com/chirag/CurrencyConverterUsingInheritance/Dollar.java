package com.chirag.CurrencyConverterUsingInheritance;

public class Dollar extends GetMoney implements CurrencyMethod {

    @Override
    public void toEuro() {
        System.out.println(getMoney + " Dollar = " + getMoney * 0.96 + " Euros ");
    }

    @Override
    public void toDollar() {
        System.out.println(getMoney + " Dollar = " + getMoney + " Dollar ");
    }

    @Override
    public void toRupees() {
        System.out.println(getMoney + " Dollar = " + getMoney * 67.99 + " Ruppes ");
    }

    @Override
    public void toPound() {
        System.out.println(getMoney + " Dollar = " + getMoney * 0.81 + " Pounds ");
    }

    public void main(String[] args) {
        Dollar objDollar = new Dollar();
    }

    public void Dollar(int currencyTo) {
        switch (currencyTo) {
            case 1:
                toEuro();
                break;
            case 2:
                toDollar();
                break;
            case 3:
                toRupees();
                break;
            case 4:
                toPound();
                break;

        }

    }

}
