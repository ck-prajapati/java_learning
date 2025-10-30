package com.chirag.core.Collection;

import java.util.Hashtable;

public class HashtableImplementation {

	public static void main(String[] args) {

		Hashtable<Integer, String> nametable = new Hashtable<Integer, String>();

		nametable.put(1, "ABC");
		nametable.put(2, "Chirag");
		nametable.put(4, "Hitesh");
		nametable.put(3, "chirag");
		nametable.put(5, "Jay");
		nametable.put(7, "Chirag");
		nametable.put(8, "ABC");
		nametable.put(6, "XYZ");

		System.out.println(
				"\n Nametable Size : " + nametable.size() + " \n nametable Contain : \n " + nametable.entrySet());
		System.out.println(" Keyset of nametable are : " + nametable.keySet());
		System.out.println(" value of nametable are : " + nametable.values());

		System.out.println("\n get value of key 2 : " + nametable.get(2));
		System.out.println(" nametable Contain Chirag. : " + nametable.contains("Chirag"));
		System.out.println(" nametable contain key 3 . : " + nametable.containsKey(3));
		System.out.println(" nametable contain chirag : " + nametable.containsValue("chirag"));

		System.out.println(" at key 1 ABC Replaced With DEF : " + nametable.replace(1, "ABC", "DEF"));
		System.out.println(
				" at key 2 Chirag Replace with chirag prajapati : " + nametable.replace(2, "Chirag Prajapati"));
		System.out.println(" After Replace Element :\n " + nametable.entrySet());

		System.out.println("Queue :");

	}
}
