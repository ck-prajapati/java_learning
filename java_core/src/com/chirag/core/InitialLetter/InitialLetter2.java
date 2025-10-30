package com.chirag.core.InitialLetter;

import java.io.IOException;
import java.util.Scanner;

public class InitialLetter2 {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
		
		String name;
        StringBuilder initials= new StringBuilder();
        char x;
		int len;
		System.out.println("Enter The Name : ");
		name= sc.nextLine();
		
		name = name.trim();
        len=name.length();
		
		for(int i=0;i<len;i++)
		{
			x=name.charAt(i);
			if(x == ' ')
			{
				initials.append(name.charAt(i + 1));
			}
			initials = new StringBuilder(initials.toString().trim());
		}
			System.out.println(initials);
		
	}

}
