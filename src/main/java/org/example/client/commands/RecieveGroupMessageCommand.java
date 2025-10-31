package org.example.client.commands;

import org.example.client.GroupHandler;
import org.example.client.Message;
import org.example.server.StringToJsonConverter;
import org.json.JSONObject;

public class RecieveGroupMessageCommand implements Command{
    private String name;

    public RecieveGroupMessageCommand(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute(String jsonString) {
        System.out.println("HEY I AM IN RECIEVE GROUP MESSAGE");
        JSONObject jsonObject = StringToJsonConverter.convert(jsonString);
        String groupName = jsonObject.getString("name");
        JSONObject msgJsonObject = jsonObject.getJSONObject("message");
        Message message = new Message();
        message.setMessage(msgJsonObject.getString("message"));
        message.setFrom(msgJsonObject.getString("from"));
//        message.setDate(msgJsonObject.getString("date"));
        GroupHandler.getInstance().receiveMessage(groupName,message);
    }
}
