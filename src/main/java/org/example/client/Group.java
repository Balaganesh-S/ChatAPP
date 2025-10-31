package org.example.client;

import org.example.mobile.Contact;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private String name;
    private List<String> members = new ArrayList<>();
    List<Message> messsages = new ArrayList<>();

    public Group(String name) {
        this.name = name;
    }

    public void viewMessages() {}
    public void viewParticipant() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getMembers() {
        return members;
    }

    public void setMembers(List<String> members) {
        this.members = members;
    }

    public List<Message> getMesssages() {
        return messsages;
    }

    public void setMesssages(List<Message> messsages) {
        this.messsages = messsages;
    }
}
