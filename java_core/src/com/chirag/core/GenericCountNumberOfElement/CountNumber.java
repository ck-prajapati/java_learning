package com.chirag.core.GenericCountNumberOfElement;

import java.util.Collection;

public class CountNumber {

	public static <T> int count(Collection<T> col, NumberType<T> type) {

		int count = 0;

		for (T element : col) {
			if (type.checknumbertype(element)) {
				System.out.println(element);
				count++;

			}
		}
		return count;

	}

}
