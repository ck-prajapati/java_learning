package com.chirag.program.EmployeeSortingUsingStream;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EmployeeSortingUsingStream {

    public static void main(String[] args) {

        List<String> listEmployee = new ArrayList<String>();
        listEmployee.add("Hitesh");
        listEmployee.add("Abhishek");
        listEmployee.add("Haresh");
        listEmployee.add("Harshvijay");
        listEmployee.add("Chirag");
        listEmployee.add("Honey");

        System.out.println("===================Before Sorting");
        for (String s : listEmployee) {
            System.out.println(s);
        }

        System.out.println("=============After Sorting");

        listEmployee.stream().sorted()
                // .map(String::toUpperCase)
                .forEach(System.out::println);

    }

}
