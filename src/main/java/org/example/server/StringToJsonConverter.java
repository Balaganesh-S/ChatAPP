package org.example.server;


import org.json.JSONObject;

public class StringToJsonConverter {
    public static JSONObject convert(String data) {
        JSONObject jsonObject = new JSONObject(data);
        return jsonObject;
    }
}
