package org.example.client.commands;

import org.example.client.ChatsHandler;
import org.example.server.StringToJsonConverter;
import org.json.JSONObject;

public class RecieveMessageCommand implements Command{
    private String name;

    @Override
    public String getName() {
        return name;
    }

    public RecieveMessageCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute(String jsonString) {
        System.out.println("hey i am in receive message cmd");
        JSONObject jsonObject = StringToJsonConverter.convert(jsonString);
        ChatsHandler.getInstance().recieveChat(jsonObject);
    }

}
