package org.example.console;

import org.example.client.GroupHandler;

public class SendMessageToGroupCommand implements Command{
    private String name;

    public SendMessageToGroupCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        System.out.println("i am in send msg to group");
        GroupHandler groupHandler = GroupHandler.getInstance();
        groupHandler.sendMessage();
    }

    @Override
    public String getName() {
        return name;
    }
}
