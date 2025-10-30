package com.chirag.core.Collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetImplementation {

	public static void main(String[] args) {

		HashSet<String> colorset = new HashSet<String>();

		colorset.add("Blue");
		colorset.add("Red");
		colorset.add("Pink");
		colorset.add("Red");
		colorset.add("Pink");
		colorset.add("RED");
		colorset.add("ABC");

		System.out.println("\nSize of colorset : " + colorset.size());
		Iterator<String> colorsetIterator = colorset.iterator();

		while (colorsetIterator.hasNext()) {
			System.out.println(colorsetIterator.next());
		}

		System.out.println("\nCheck colorset Conatain Red color? : " + colorset.contains("Red"));
		System.out.println("Check colorset Empty?  true or False :" + colorset.isEmpty());
		System.out.println("Remove ABC From colorset : " + colorset.remove("ABC"));

		System.out.println(colorset);

		Set<String> colorsetclone = new HashSet<String>();

		colorsetclone.addAll(colorset);

		Iterator<String> cloneIterator = colorsetclone.iterator();
		while (cloneIterator.hasNext()) {
			System.out.println(cloneIterator.next());
		}

		System.out.println("\ncolorsetclone Contain all element of colorset : " + colorsetclone.containsAll(colorset));
		System.out.println("colorsetclone is equal to colorset : " + colorsetclone.equals(colorset));
		System.out.println("Pink color removed from colorsetclone : " + colorsetclone.remove("Pink"));
		System.out.println("" + colorsetclone.containsAll(colorset));
		System.out.println(colorsetclone);

		System.out.println("\nConvert Array set Into Array :");
		String[] colorArray = colorsetclone.toArray(new String[0]);

		for (String color : colorArray)
			System.out.println(color);

	}
}
