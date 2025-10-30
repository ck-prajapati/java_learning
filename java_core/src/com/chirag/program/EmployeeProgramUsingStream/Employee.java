package com.chirag.program.EmployeeProgramUsingStream;

import java.util.List;

public class Employee {

	private int id;
	private String name;
	private List<Address> address;
	private String designation;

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

	public List<Address> getAddress() {
		return address;
	}

	public void setAddress(List<Address> address2) {
		this.address = address2;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Employee(int id, String name, List<Address> address, String designation) {
		setId(id);
		setName(name);
		setAddress(address);
		setDesignation(designation);
	}

}
