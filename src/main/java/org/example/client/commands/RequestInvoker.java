package org.example.client.commands;

import org.example.server.StringToJsonConverter;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RequestInvoker {
    private static RequestInvoker instance;
    private RequestInvoker() {}
    private Map<String,Command > commands = new LinkedHashMap<>();

    public void addCommands(Command command) {
        commands.put(command.getName(),command);
    }

    public void invoker(String jsonString) {
        System.out.println("hey I am inside invoker!");
        JSONObject jsonObject = StringToJsonConverter.convert(jsonString);

        String type  = jsonObject.getString("type");

        Command command = commands.get(type);

        command.execute(jsonString);
    }

    public static RequestInvoker getInstance() {
        if (instance == null) {
            instance = new RequestInvoker();
        }
        return instance;
    }
}
