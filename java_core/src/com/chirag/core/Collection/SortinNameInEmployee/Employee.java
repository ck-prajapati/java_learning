package com.chirag.core.Collection.SortinNameInEmployee;

import java.util.Date;

public class Employee {

	private long id;
	private String name;
	private String designation;
	private String address;
	private String degree;
	private Date doj;

	public Employee(long id, String name, String address, String designation, String degree, Date doj) {

		setId(id);
		setName(name);
		setAddress(address);
		setDesignation(designation);
		setDegree(degree);
		setDoj(doj);

	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public Date getDoj() {
		return doj;
	}

	public void setDoj(Date doj) {
		this.doj = doj;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", designation=" + designation + ", address=" + address
				+ ", degree=" + degree + ", doj=" + doj + "]";
	}

}
