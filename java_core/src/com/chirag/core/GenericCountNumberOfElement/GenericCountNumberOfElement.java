package com.chirag.core.GenericCountNumberOfElement;

import java.util.Arrays;
import java.util.List;

public class GenericCountNumberOfElement {

	public static void main(String[] args) {

		List<Integer> number = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		int count = CountNumber.count(number, new OddNumberType());
		System.out.println("Total Odd Number : " + count);

		int countprime = CountNumber.count(number, new PrimeNumberType());
		System.out.println("Total Prime Number : " + countprime);
	}

}
