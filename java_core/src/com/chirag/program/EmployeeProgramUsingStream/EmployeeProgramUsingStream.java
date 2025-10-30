package com.chirag.program.EmployeeProgramUsingStream;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class EmployeeProgramUsingStream {

    public static void main(String[] args) {

        List<Company> company = getCompanies();

        List<Employee> str = company.stream().map(Company::getEmployees)
                .flatMap(Collection::stream).toList();

        System.out.println("Using Stream and Flatmap");

        for (Employee string : str) {
            System.out.println(string.getName());
        }

        System.out.println("Using Iterator");
        Iterator<Company> itr = company.listIterator();
        Iterator<Company> itr1 = company.listIterator();
        while (itr.hasNext() && itr1.hasNext()) {
            System.out.println("Company Name : " + itr.next().getName());
            System.out.println("Company Employees :");

            for (Employee employee : itr1.next().getEmployees()) {
                System.out.println(employee.getName());
            }

        }
    }

    private static List<Company> getCompanies() {
        List<Address> address = List.of(
                new Address(11, "Anand1", "Anand2", "Anand", 388001));
        List<Employee> e1 = Arrays.asList(
                new Employee(11, "Hitesh", address, "Developer"),
                new Employee(12, "Hit", address, "Developer"),
                new Employee(13, "Hi", address, "Developer"),
                new Employee(14, "Abhi", address, "Developer"),
                new Employee(15, "Haresh", address, "Developer"));
        List<Address> address1 = List.of(
                new Address(12, "Anand1", "Anand2", "Anand", 388202));
        List<Employee> e2 = Arrays.asList(
                new Employee(21, "Haresh", address1, "Developer"),
                new Employee(22, "Hari", address1, "Developer"),
                new Employee(23, "Hit", address1, "Developer"),
                new Employee(24, "Chirag", address1, "Developer"),
                new Employee(25, "Ha", address1, "Designer"));

        Company c1 = new Company(525252, "chirag", e1, "Baroda");
        Company c2 = new Company(515151, "Google", e2, "Anand");

        return Arrays.asList(c1, c2);
    }

}
