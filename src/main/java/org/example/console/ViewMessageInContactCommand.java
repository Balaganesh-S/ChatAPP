package org.example.console;

import org.example.client.ChatsHandler;

public class ViewMessageInContactCommand implements Command{
    private String name;

    public ViewMessageInContactCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        System.out.println("i am in view contact msg");
        ChatsHandler.getInstance().viewChat();
    }

    @Override
    public String getName() {
        return name;
    }
}
