package com.chirag.core.Java8ExampleDemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Java8Example {

	public static void main(String[] args) {

		List<Integer> numberList = new ArrayList<Integer>();

		for (int i = 1; i <= 10; i++)
			numberList.add(i);

        for (Integer i : numberList) {
            System.out.println("Iterator Value : " + i);
        }

		numberList.forEach(System.out::println);
	}
}
