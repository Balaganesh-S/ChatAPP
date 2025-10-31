package org.example.server;

import org.json.JSONObject;

import java.nio.channels.SocketChannel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Database {
    public static Map<String, SocketChannel> userSocketChannelMap = new ConcurrentHashMap<String,SocketChannel>();
    public static HashMap<String, String> account = new HashMap<>();
    public static HashMap<String, List<JSONObject>> pendingMessages = new HashMap<>();

}
