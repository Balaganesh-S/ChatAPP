package org.example.server.command;

import org.example.server.StringToJsonConverter;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

public class CommandInvoker {
    private Map<String,Command> commandMap = new LinkedHashMap<>();
    public void addCommand(Command command) {
        commandMap.put(command.getName(),command);
    }
    public void invoke(String jsonString) {
        JSONObject jsonObject = StringToJsonConverter.convert(jsonString);
        String type = jsonObject.getString("type");
        Command command = commandMap.get(type);
        command.execute(jsonObject);

    }
}
