package com.chirag.core.HashCodeExample;

public class Employee1 {
	
	public int empid=5;

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + empid;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee1 other = (Employee1) obj;
		if (empid != other.empid)
			return false;
		return true;
	}

	
//	public int hashCode()
//	{
//		return empid;
//	}
}
