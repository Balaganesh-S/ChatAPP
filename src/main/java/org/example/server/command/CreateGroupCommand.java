package org.example.server.command;

import org.example.server.GroupMessageHandler;
import org.json.JSONObject;

public class CreateGroupCommand implements Command{
    private String name;

    public CreateGroupCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute(JSONObject jsonObject) {
        System.out.println("hey I am in create group cmd!");
        GroupMessageHandler.getInstance().sendGroupCreationRequest(jsonObject);
    }

    @Override
    public String getName() {
        return name;
    }
}
