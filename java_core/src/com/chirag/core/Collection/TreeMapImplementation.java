package com.chirag.core.Collection;

import java.util.TreeMap;

public class TreeMapImplementation {

	public static void main(String[] args) {

		TreeMap<Integer, String> namemap = new TreeMap<>();

		namemap.put(1, "Chirag");
		namemap.put(2, "Hitesh");
		namemap.put(4, "chirag");
		namemap.put(3, "Prajapati");
		namemap.put(6, "ABC");
		namemap.put(5, "Chirag");
		namemap.put(7, "jay");
		namemap.put(8, "Xyz");

		System.out.println(" namemap size : " + namemap.size());
		System.out.println(" namemap key and value : \n " + namemap.entrySet());

		System.out.println("\n namemap Descending Order : \n " + namemap.descendingMap());

		System.out.println("\n First key : " + namemap.firstKey());
		System.out.println(" Last key : " + namemap.lastKey());
		System.out.println("\n First Entry : " + namemap.firstEntry());
		System.out.println(" Last Entry : " + namemap.lastEntry());
		System.out.println(" Get Element from key 5 : " + namemap.get(5));

		System.out.println(" Element Lower Entry then 3   : " + namemap.lowerEntry(3));
		System.out.println(" Element Entry Lower or Equal 3   : " + namemap.floorEntry(3));
		System.out.println(" Element Entry higher then 2   : " + namemap.higherEntry(2));
		System.out.println(" Element Entry higher or Equal 2   : " + namemap.ceilingEntry(2));

		System.out.println("\n Replace ABC to DEF at key 6 : " + namemap.replace(6, "ABC", "DEF") + "\n " + namemap);

		System.out.println("\n headmap(2)  : " + namemap.headMap(2));
		System.out.println(" tailmap(2)  : " + namemap.tailMap(2));
		System.out.println(" submap(2,6) : " + namemap.subMap(2, 6));

		System.out.println("\n Remove Element 6 : " + namemap.remove(6) + "\n " + namemap);
		System.out.println(" pollFirst() : " + namemap.pollFirstEntry() + "\n " + namemap);
		System.out.println(" pollLast() : " + namemap.pollLastEntry() + "\n " + namemap);

	}

}
