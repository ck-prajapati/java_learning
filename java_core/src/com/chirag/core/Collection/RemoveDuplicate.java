package com.chirag.core.Collection;

import java.util.ArrayList;

public class RemoveDuplicate {

	ArrayList<String> list = new ArrayList<String>();

	public void addList() {

		list.add("ABC");
		list.add("DEF");
		list.add("ABC");
		list.add("EFG");
		list.add("DEF");

		System.out.println("without Duplicate List " + list);

	}

	public void removeDuplicate() {

		Object[] st = list.toArray();
		for (Object s : st) {
			if (list.indexOf(s) != list.lastIndexOf(s)) {
				list.remove(list.lastIndexOf(s));
			}
		}

		System.out.println("Distinct List " + list);

	}

	public static void main(String[] args) {
		RemoveDuplicate objrm = new RemoveDuplicate();
		objrm.addList();
		objrm.removeDuplicate();

	}
}
