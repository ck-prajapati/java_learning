package com.chirag.core.GenericCountNumberOfElement;

public class OddNumberType extends NumberType<Integer> {

	@Override
	public boolean checknumbertype(Integer value) {

		return value % 2 != 0;

	}

}
