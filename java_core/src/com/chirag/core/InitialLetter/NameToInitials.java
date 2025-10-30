/*Write a Java program to print the initials of an entered name. 
 * This program will interactively ask the user to enter a name and display his/her initials.

eg: Enter Name :  Manali Surendra Bhosale
You initials : MSB*/

package com.chirag.core.InitialLetter;

import java.util.*;

public class NameToInitials {

		//Declared Variable
	Scanner sc_Name = new Scanner(System.in);
	String name;
	String initial = "";

	//Get Input From User
	public void getName() {

		System.out.println("Enter Name : ");
		name = sc_Name.nextLine();

	}

		//Main Logic to find Initial From String
	public void findInitialLetter() {
		//!=null
		
		//if(name == true)
		//if(name)
		name = name.trim();
		
		if (!name.isEmpty()) {
			String[] splitname = name.split(" ");
			
			for (String value : splitname) {
			
				initial += value.substring(0, 1);
				}
			
			System.out.println("Output is : " + initial);
		} else {
			System.out.println("Input Name First");
		}

	}

		//Simply Call Methods 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		NameToInitials objInitial = new NameToInitials();

		objInitial.getName();

		objInitial.findInitialLetter();
	}
	
	//Use string utils
	
	//Commons API.
}
