package org.example.client;

import java.util.ArrayList;
import java.util.List;

public class Chat {
    private String number;
    private String name;
    private List<String> messages = new ArrayList<>(); //the string needs to be changed to Message and in ChatHandler also while listing

    public Chat(String number, String name) {
        this.number = number;
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }
}
