package com.chirag.core.Java8ExampleDemo;

public class DefaultAndStaticMathodInInterface implements Interface1, Interface2 {

    public static void main(String[] args) {

    }

    @Override
    public void method2(String str) {

    }

    @Override
    public void method1(String str) {

    }

    @Override
    public void log(String str) {

        System.out.println("My class Logging :: " + str);
        Interface1.print("abc");

    }

}
