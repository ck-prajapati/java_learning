package com.chirag.core.InitialLetter;

import java.io.IOException;
import java.util.Scanner;

import org.apache.commons.lang3.StringUtils;

public class NameInitialUsingStringUtils {

	Scanner scUserName = new Scanner(System.in);

	String name, initials = "";
	int len;

	public void checkInput(String name) {
		if (this.name.isEmpty()) {
			System.out.println("inValid Name Input");
			getInput();
		} else {
			genrateInitials();
		}
	}

	public void genrateInitials() {
		// name = StringUtils.leftPad(name, name.length() + 1, " ");
		String[] arrayName = StringUtils.split(name, " ");

		len = arrayName.length;
		for (int i = 0; i < len; i++) {

			initials += StringUtils.abbreviate(arrayName[i], 4);
		}

		initials = StringUtils.replace(initials, ".", "");

		System.out.println(initials.toUpperCase());
	}

	public void getInput() {

		System.out.println("Enter The Name : ");
		name = scUserName.nextLine();

		checkInput(name);
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		NameInitialUsingStringUtils objNameToInitial = new NameInitialUsingStringUtils();

		objNameToInitial.getInput();

	}

}
