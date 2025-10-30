package com.chirag.core.Collection;

import java.util.LinkedHashMap;

public class LinkedHashMapImplementation {

	public static void main(String[] args) {

		LinkedHashMap<Integer, String> namemap = new LinkedHashMap<>();

		namemap.put(1, "Chirag");
		namemap.put(2, "Hitesh");
		namemap.put(4, "chirag");
		namemap.put(3, "Prajapati");
		namemap.put(6, "ABC");

		System.out.println(" namemap size : " + namemap.size());
		System.out.println(" namemap key and value : \n " + namemap.entrySet());

		System.out.println("\n namemap keyset : " + namemap.keySet());
		System.out.println(" namemap valueset :" + namemap.values());
		System.out.println(" namemap replacevalue ABC to XYZ At Key 6 : " + namemap.replace(6, "XYZ"));
		System.out.println("\n After replace :\n " + namemap.entrySet());

		System.out.println("\n Retrive value from key 1 : " + namemap.get(1));
		System.out.println(" namemap contain key 4 ? true or false : " + namemap.containsKey(4));
		System.out.println(" namemap contain value chirag ? true or false : " + namemap.containsValue("chirag"));

		System.out.println(" Remove value at key 6 : " + namemap.remove(6));
		System.out.println("\n namemap size After remove key 6: " + namemap.size());
		System.out.println(" namemap key and value : \n " + namemap.entrySet());
	}

}
