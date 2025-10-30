package com.chirag.core.Collection.SortinNameInEmployee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

public class SortinNameInEmployee {

	public static void main(String[] args) {

		ArrayList<Employee> objArray = new ArrayList<Employee>();
		objArray.add(new Employee(1, "Amar", "Anand", "Developer", "MCA", new Date(12 - 12 - 2016)));
		objArray.add(new Employee(2, "navin", "Anand", "Developer", "MCA", new Date(12 - 12 - 2016)));
		objArray.add(new Employee(3, "Raj", "Anand", "Developer", "MCA", new Date(12 - 12 - 2016)));
		objArray.add(new Employee(4, "Chirag", "Anand", "Developer", "MCA", new Date(12 - 12 - 2016)));

		System.out.println("Sorting by Name...");

		Collections.sort(objArray, new NameComparator());

		Iterator<Employee> itr = objArray.iterator();

		while (itr.hasNext()) {
			Employee e1 = (Employee) itr.next();
			System.out.println(" ID : " + e1.getId() + " Name : " + e1.getName() + " Address : " + e1.getAddress());
		}

	}

}
