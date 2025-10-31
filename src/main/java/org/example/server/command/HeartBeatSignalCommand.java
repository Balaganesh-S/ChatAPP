package org.example.server.command;

import org.example.server.MessageHandler;
import org.json.JSONObject;

public class HeartBeatSignalCommand implements Command{
    private String name;

    public HeartBeatSignalCommand(String name) {
        this.name = name;
    }


    @Override
    public void execute(JSONObject jsonObject) {
        System.out.println("I am in heart beat signal cmd!");
        new MessageHandler().checkAndSendPendingMessages(jsonObject.getString("number"));
    }

    @Override
    public String getName() {
        return name;
    }
}
