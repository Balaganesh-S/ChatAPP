package org.example.mobile;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

public class PhoneBook {
    private List<Contact> contacts = new ArrayList<>();
    public PhoneBook() {
        contacts.add(new Contact("Mathavan","999"));
        contacts.add(new Contact("johan","6666"));
        contacts.add(new Contact("Beni","99999999"));
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }
}
