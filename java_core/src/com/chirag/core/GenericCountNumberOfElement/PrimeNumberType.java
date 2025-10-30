package com.chirag.core.GenericCountNumberOfElement;

public class PrimeNumberType extends NumberType<Integer> {

	@Override
	public boolean checknumbertype(Integer value) {

		int count = 0;
		boolean flag = false;

		for (int i = 2; i <= value; i++) {
			if (value % i == 0)
				count++;
		}

		if (count < 2 && count > 0)
			flag = true;

		return flag;

	}

}
