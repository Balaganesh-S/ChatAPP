package org.example.server;

public class User {
    private String name;
    private String number;

    public User(String number, String name) {
        this.number = number;
        this.number = number;
        this.name = name;
    }

    public User() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
