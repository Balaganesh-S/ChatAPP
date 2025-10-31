package org.example.console;

import org.example.client.GroupHandler;

public class ViewMessageInGroupCommand implements Command{
    private String name;

    public ViewMessageInGroupCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        System.out.println("i am in view contact group");
        GroupHandler.getInstance().viewGroup();
    }

    @Override
    public String getName() {
        return name;
    }
}
