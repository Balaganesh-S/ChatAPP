package org.example.server.command;

import org.json.JSONObject;

public interface Command {
    public void execute(JSONObject jsonObject);
    public String getName();
}
