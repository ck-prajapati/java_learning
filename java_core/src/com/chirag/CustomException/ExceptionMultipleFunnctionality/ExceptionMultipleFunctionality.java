package com.chirag.CustomException.ExceptionMultipleFunnctionality;

import java.util.Scanner;

public class ExceptionMultipleFunctionality {

    private static int no1;
    private static int no2;
    String[] str = {"chirag"};

    public void performDivision() throws MyCustomException {

        System.out.println("Entered in performDivision()");

        if (no2 == 0) {
            throw new MyCustomException("Arithmetic Exception...");
        } else {
            System.out.println(no1 = no1 / no2);
        }

    }

    public void performFileOperation() throws CustomIOException {
        System.out.println("Entered in performFileOperation()");

        // new CustomIOException("IO Exception generated...").printStackTrace();
    }

    public void storeArray() throws CustomArrayIndexOutofBindException {

        System.out.println("Entered in storeArray()");

        if (no1 > str.length) {
            throw new CustomArrayIndexOutofBindException(
                    "Custom Array Index Out Of Bind Exception Generated...");
        }
    }

    public static void main(String[] args) {
        ExceptionMultipleFunctionality ex = new ExceptionMultipleFunctionality();
        try {

            System.out.println("Enter in main :");

            Scanner scinput = new Scanner(System.in);
            System.out.println("Enter two number : ");
            no1 = scinput.nextInt();
            no2 = scinput.nextInt();
            ex.performDivision();

            ex.performFileOperation();

            System.out.println("Enter position to Access data");
            no1 = scinput.nextInt();
            ex.storeArray();

            System.out.println("Exit Main");

        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
    }
}
