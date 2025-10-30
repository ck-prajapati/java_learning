package com.chirag.core.Collection;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListImplementation {

	public static void main(String[] args) {

		LinkedList<String> linklist = new LinkedList<String>();

		linklist.add("chirag");
		linklist.add("Chirag");
		linklist.add("Hitesh");
		linklist.add(2, "Element"); // Add Element by given position
		linklist.addFirst("ABC");
		linklist.addLast("XYZ");
		linklist.add(5, "chirag");

		System.out.println(" Linked List Content : " + linklist);

		System.out.println("\n Retrive and Check Data In Linked List  : ");
		System.out.println(" get by Index = 1 : " + linklist.get(1));
		System.out.println(" get by method getfirst() : " + linklist.getFirst());
		System.out.println(" get by method getLast() : " + linklist.getLast());
		System.out.println(" get by Method peekFirst()" + linklist.peekFirst());
		System.out.println(" get by method peekLast()" + linklist.peekLast());
		System.out.println(" get by method peek()" + linklist.peek());
		System.out.println(" Find Index of 'Element' : " + linklist.indexOf("Element"));
		System.out.println(" LastIndex of 'chirag' : " + linklist.lastIndexOf("chirag"));
		System.out.println(" List Contain 'chirag'? : " + linklist.contains("chirag"));

		System.out.println("\n Size Of Linked List Before Remove Element : " + linklist.size());
		System.out.println(" Linked List Contain Before Remove Any Element");

		System.out.println("\n Print List Using Iterator");
		Iterator<String> linkIterator = linklist.iterator();

		while (linkIterator.hasNext()) {
			System.out.println(linkIterator.next());
		}

		linklist.set(linklist.indexOf("Chirag"), "Chirag Prajapati");
		System.out.println("\n Updated/replace Chirag to Chirag Prajapati : " + linklist);

		System.out.println("\n Method Of Remove Element From linked List : ");
		// linklist.remove(4);
		linklist.remove("Element");
		System.out.println(" Remove Element by removeFirst() : " + linklist.removeFirst());
		System.out.println(" Remove Element by removeLast() : " + linklist.removeLast());

		System.out.println("\n Linked List Content After Remove Elements : " + linklist);
		System.out.println(" Size Of Linked List After Remove Element : " + linklist.size());
		System.out.println(" Remove Element 'chirag' by poll() : " + linklist.poll());
		System.out.println(" Remove Element 'chirag' by pollLast() : " + linklist.pollLast());
		System.out.println(" Remove Element 'Chirag Prajapati' by pollFirst() : " + linklist.pollFirst());

		System.out.println(linklist);
		linklist.clear();
		System.out.println("After Clear List : " + linklist);

	}

}
