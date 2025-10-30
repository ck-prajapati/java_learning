package com.chirag.core.Collection;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;

public class SortingWordUsingCollection {

	public static void main(String[] args) throws IOException {
		String[] words = null;

		Path readFile = Paths.get("E:\\Test.txt");
		Path writeFile = Paths.get("E:\\NewTest.txt");

		try (BufferedReader reader = Files.newBufferedReader(readFile);
				BufferedWriter writer = Files.newBufferedWriter(writeFile)) {

			String currentLine = reader.readLine();
			ArrayList<String> sortlist = new ArrayList<String>();

			while (currentLine != null) {

				System.out.println(currentLine.toString());
				words = currentLine.split(" ");
				currentLine = reader.readLine();
			}

			for (String value : words) {
				sortlist.add(value);
			}

			Collections.sort(sortlist);

			for (String sortedWord : sortlist) {
				writer.write(sortedWord);
			}

			System.out.println(sortlist);

		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
