package com.chirag.core.InitialLetter;

import java.io.IOException;
import java.util.Scanner;

public class InitialLetter1 {

	private static Scanner sc;

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		sc = new Scanner(System.in);

		String name, initials = "";
		char x;
		int len;
		System.out.println("Enter The Name : ");
		name = sc.nextLine();

		name = name.trim();
		
		len = name.length();

		for (int i = 0; i < len; i++) {
			x = name.charAt(i);
			if (x == ' ') {
				initials += name.charAt(i + 1);
			}
			initials = initials.trim();
		}
		System.out.println(initials);

	}

}
