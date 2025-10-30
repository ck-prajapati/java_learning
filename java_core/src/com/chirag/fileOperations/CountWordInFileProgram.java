package com.chirag.fileOperations;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class CountWordInFileProgram {

    public static void main(String[] args) throws IOException {

        try (BufferedInputStream bis = new BufferedInputStream(new
                FileInputStream("E:\\Test.txt"))) {
            while (bis.available() > 0) {
                System.out.print((char) bis.read());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
