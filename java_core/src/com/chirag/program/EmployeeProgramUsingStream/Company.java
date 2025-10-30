package com.chirag.program.EmployeeProgramUsingStream;

import java.util.List;

public class Company {

	private int id;
	private String name;

	private List<Employee> employees;
	private String add;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}

	public String getAdd() {
		return add;
	}

	public void setAdd(String add) {
		this.add = add;
	}

	public Company(int id, String name, List<Employee> e1, String add) {
		setId(id);
		setName(name);
		setEmployees(e1);
		setAdd(add);

	}

	// public Company(List<? extends Object> list)
	// {
	// @SuppressWarnings("unchecked")
	// Iterator<Object> itr=(Iterator<Object>) list.iterator();
	//
	// while(itr.hasNext())
	// {
	// setId((int) itr.next());
	// setName( (String) itr.next());
	// setAddress( (String) itr.next());
	//
	// }
	//
	// }
}
