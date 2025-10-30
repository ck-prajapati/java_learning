package com.chirag.CurrencyConverterUsingInheritance;

public class Rupees extends GetMoney implements CurrencyMethod {

	@Override
	public void toEuro() {
		System.out.println(getMoney + " Ruppes = " + getMoney * 0.014 + " Euros ");
	}

	@Override
	public void toDollar() {
		System.out.println(getMoney + " Ruppes = " + getMoney * 0.015 + " Dollar ");
	}

	@Override
	public void toRupees() {
		System.out.println(getMoney + " Ruppes = " + getMoney + " Ruppes ");	
	}

	@Override
	public void toPound() {
		System.out.println(getMoney + " Ruppes = " + getMoney * 0.012 + " Pounds ");		
	}


	public void main(String args[]) {
		Rupees objRupees = new Rupees();
	}


	public void Rupees(int currencyTo) {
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
