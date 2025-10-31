package org.example.server.command;

import org.example.server.GroupMessageHandler;
import org.json.JSONObject;

public class MessageSendToGroupCommand implements Command{
    private String name;

    public MessageSendToGroupCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute(JSONObject jsonObject) {
        GroupMessageHandler groupMessageHandler = GroupMessageHandler.getInstance();
        groupMessageHandler.sendMessageToGroupMembers(jsonObject);
    }

    @Override
    public String getName() {
        return name;
    }

}
