package com.chirag.fileOperations;

import java.io.BufferedReader;
import java.io.FileReader;

public class CountWordFromFile {

    public static void main(String[] args) {

        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("E:\\Test.txt"))) {

            String currentLine = reader.readLine();

            while (currentLine != null) {

                System.out.println(currentLine);
                String[] words = currentLine.split(" ");

                wordCount = wordCount + words.length;

                currentLine = reader.readLine();
            }

            System.out.println("\n");
            System.out.println("Total Number of Word in Test File is : " + wordCount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
