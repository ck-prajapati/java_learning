package com.chirag.core.Collection;

import java.util.Iterator;
import java.util.Vector;

public class VectorImplementation {

	public static void main(String[] args) {

		Vector<String> vector = new Vector<String>();

		vector.addElement("chirag");
		vector.addElement("Chirag");
		vector.addElement("Hitesh");
		vector.add("Prajapati");
		vector.add(0, "ABC");
		vector.insertElementAt("Jay", 2);

		System.out.println("vector Contain : " + vector);

		System.out.println("\nReplace ABC To ABCD ");
		vector.set(0, "ABCD");

		System.out.println("Replace Chirag To Chirag Prajapati ");
		vector.setElementAt("Chirag Prajapati", vector.indexOf("Chirag"));

		System.out.println("\nget Last Index of 'chirag' : " + vector.lastIndexOf("chirag"));
		System.out.println("get element from Index = 3 : " + vector.get(3));
		System.out.println("get element from Index = 2 by elementAt() : " + vector.elementAt(2));
		System.out.println("get elemnet by firstElement() : " + vector.firstElement());
		System.out.println("get elemnet by lastElement() : " + vector.lastElement());

		System.out.println("\nSize OF Vector Before Remove : " + vector.size());
		System.out.println("Element Befor Remove : ");

		Iterator<String> vectorIterator = vector.iterator();

		while (vectorIterator.hasNext()) {
			System.out.println(vectorIterator.next());
		}
		vector.remove(0);
		vector.removeElement("Prajapati");

		System.out.println("\nSize OF Vector After remove : " + vector.size());
		System.out.println("Element After Remove : " + vector);

	}

}
