package com.chirag.core.HashCodeExample;


public class HashCodeExample {

	public static void main(String[] args)
	{
		
		HashCodeExample h=new HashCodeExample();
		System.out.println(h);
		
		Employee e=new Employee();
		System.out.println(e.hashCode());
		Employee1 e1=new Employee1();
		System.out.println(e1.hashCode());
		
		
	}

}
