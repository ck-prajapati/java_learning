package com.chirag.CurrencyConverterUsingInheritance;

import java.util.Scanner;

public class GetMoney {
	Scanner userInput = new Scanner(System.in);
	double getMoney;

	GetMoney() {
		System.out.print("Convert How Many ? ");
		getMoney = userInput.nextDouble();
	}

}
