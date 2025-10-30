package com.chirag.CurrencyConverterUsingInheritance;

public class Pounds extends GetMoney implements CurrencyMethod  {

	@Override
	public void toEuro() {
		System.out.println(getMoney + " Pound = " + getMoney * 1.19 + " Euros ");
	}

	@Override
	public void toDollar() {
		System.out.println(getMoney + " Pound = " + getMoney * 1.24 + " Dollar ");
	}

	@Override
	public void toRupees() {
		System.out.println(getMoney + " Pound = " + getMoney * 84.16 + " Ruppes ");		
	}

	@Override
	public void toPound() {
		System.out.println(getMoney + " Pound = " + getMoney + " Pounds ");	
	}
	

	public void main(String args[]) {
		Pounds objPounds = new Pounds();
	}

	public void Pounds(int currencyTo) {
		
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
