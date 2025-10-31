package org.example.client.commands;

public interface Command {
    public String getName();
    public void execute(String jsonString);
}

