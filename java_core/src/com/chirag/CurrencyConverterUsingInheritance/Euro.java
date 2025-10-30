package com.chirag.CurrencyConverterUsingInheritance;

public class Euro extends GetMoney implements CurrencyMethod {

	@Override
	public void toEuro() {
		System.out.println(getMoney + " Euros = " + getMoney + " Euros ");	
	}

	@Override
	public void toDollar() {
		System.out.println(getMoney + " Euros = " + getMoney * 1.04 + " Dollar ");
	}

	@Override
	public void toRupees() {
		System.out.println(getMoney + " Euros = " + getMoney * 70.59 + " Ruppes ");
	}

	@Override
	public void toPound() {
		System.out.println(getMoney + " Euros = " + getMoney * 0.84 + " Pounds ");
		
	}
	public void Euro(int currencyTo) {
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
	

	public void main(String[] args) {
		Euro objEuro = new Euro();
	}

}

