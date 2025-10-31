package org.example.server.command;

import org.example.server.MessageHandler;
import org.json.JSONObject;

public class MessageSendToClientCommand implements Command{
    private String name;

    public MessageSendToClientCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute(JSONObject jsonObject) {
        System.out.println("i am in message send to client!");
        String number = jsonObject.getString("number");

        String message = jsonObject.getString("message");
        String from = jsonObject.getString("from");
        new MessageHandler().sendMessage(number,message,from);
    }

    @Override
    public String getName() {
        return name;
    }
}
