package com.chirag.core.Collection;

import java.util.Iterator;
import java.util.TreeSet;

public class TreesetImplementation {

	public static void main(String[] args) {

		TreeSet<Integer> numberset = new TreeSet<Integer>();

		numberset.add(10);
		numberset.add(23);
		numberset.add(12);
		numberset.add(12);
		numberset.add(1);
		numberset.add(25);
		numberset.add(16);
		numberset.add(46);
		numberset.add(94);

		System.out.println("Size of numberset : " + numberset.size());
		Iterator<Integer> numbersetIterator = numberset.iterator();
		while (numbersetIterator.hasNext()) {
			System.out.println(numbersetIterator.next());
		}

		System.out.println("\n First Element : " + numberset.first());
		System.out.println(" Last Element : " + numberset.last());
		System.out.println(" Element Lower then 41   : " + numberset.lower(41));
		System.out.println(" Element Lower or Equal 22   : " + numberset.floor(22));
		System.out.println(" Element higher then 41   : " + numberset.higher(41));
		System.out.println(" Element higher or Equal 22   : " + numberset.ceiling(22));

		System.out.println(" headset(25)  : " + numberset.headSet(25));
		System.out.println(" tailset(25)  : " + numberset.tailSet(25));
		System.out.println(" subset(11,46) : " + numberset.subSet(11, 46));

		System.out.println("\n Element In Descending Order : " + numberset.descendingSet());

		System.out.println("\n Remove Element 16 : " + numberset.remove(16) + "\n " + numberset);
		System.out.println(" pollFirst() : " + numberset.pollFirst() + "\n " + numberset);
		System.out.println(" pollLast() : " + numberset.pollLast() + "\n " + numberset);

	}

}
