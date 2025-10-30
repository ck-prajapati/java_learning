package com.chirag.core;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentModificationException {

    public static void main(String[] args) {

        List<String> numberList = new CopyOnWriteArrayList<String>();

        numberList.add("1");
        numberList.add("2");
        numberList.add("3");
        numberList.add("4");
        numberList.add("5");
        numberList.add("6");

        for (String value : numberList) {
            if (value.equals("2")) {
                System.out.println("value: " + value + " removed.");
                numberList.remove(value);
            } else {
                System.out.println("value : " + value);
            }
        }
        System.out.println("Get Index 1 Value: " + numberList.get(1));

        /*Map<String, String> myMap = new ConcurrentHashMap<>();
        myMap.put("1", "1");
        myMap.put("2", "2");
        myMap.put("3", "3");

        Iterator<String> it1 = myMap.keySet().iterator();
        while
        (it1.hasNext()) {
            String key = it1.next();
            System.out.println("Map Value:" + myMap.get(key));
            if
            (key.equals("2")) {
                myMap.put("1", "4");
                myMap.put("4", "4");
            }
        }*/
    }
}
