package com.chirag.program.EmployeeProgramUsingStream;

public class Address {

    private int id;
    private String line1, line2, city;
    private int pincode;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLine1() {
        return line1;
    }

    public void setLine1(String line1) {
        this.line1 = line1;
    }

    public String getLine2() {
        return line2;
    }

    public void setLine2(String line2) {
        this.line2 = line2;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    public Address(int id, String line1, String line2, String city, int pincode) {
        setId(id);
        setLine1(line1);
        setLine2(line2);
        setCity(city);
        setPincode(pincode);
    }
}
