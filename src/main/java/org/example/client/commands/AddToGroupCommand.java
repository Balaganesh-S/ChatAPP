package org.example.client.commands;

import org.example.client.GroupHandler;
import org.example.server.StringToJsonConverter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class AddToGroupCommand implements Command {
    private String name;

    public AddToGroupCommand(String name) {
        this.name = name;
    }


    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute(String jsonString) {
        System.out.println("I am in Add to group command");
        JSONObject jsonObject = StringToJsonConverter.convert(jsonString);
        String name = jsonObject.getString("name");
        JSONArray array = jsonObject.getJSONArray("members");
        List<String> numbers = new ArrayList<>();
        for (int i = 0;i<array.length();i++) {
            String number = array.get(i).toString();
            numbers.add(number);
        }
        GroupHandler.getInstance().createGroup(name,numbers,false);
    }
}
