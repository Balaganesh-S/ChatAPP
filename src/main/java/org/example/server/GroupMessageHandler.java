package org.example.server;

import org.example.client.GroupHandler;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.List;

public class GroupMessageHandler {
    private DataSender dataSender = ApplicationContextHolder.get().getDataSender();
    private static GroupMessageHandler instance;
    private GroupMessageHandler() {}

    public void sendMessageToGroupMembers(JSONObject jsonObject) {
        JSONObject msgJsonObject = jsonObject.getJSONObject("message");
        String from = jsonObject.getString("from");
        String groupName = jsonObject.getString("name");
        JSONArray members = jsonObject.getJSONArray("members");

        for (int i=0; i<members.length();i++) {
            String number= members.get(i).toString();
            if (number.equals(from)) continue; // it stops sending msg to sender again
            System.out.println(number);
            JSONObject jsonObject1 = new JSONObject();
            jsonObject1.put("type","RECEIVE-GROUP-MESSAGE");
            jsonObject1.put("name",groupName);
            jsonObject1.put("message",msgJsonObject);
            jsonObject1.put("from",from);
            SocketChannel recieverSocket = Database.userSocketChannelMap.get(number);
            try {
                dataSender.send(recieverSocket,jsonObject1.toString());
            } catch (IOException e) {
                e.printStackTrace();
                try {
                    recieverSocket.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                List<JSONObject> pendingMessages = Database.pendingMessages.get(number);
                if (pendingMessages == null || pendingMessages.isEmpty()) {
                    List<JSONObject> jsonObjects = new ArrayList<>();
                    Database.pendingMessages.put(number,jsonObjects);
                }
                Database.pendingMessages.get(number).add(jsonObject);
            }
        }
    }
    public void sendGroupCreationRequest(JSONObject jsonObject) {
        jsonObject.put("type","ADD-TO-GROUP");
        JSONArray members = jsonObject.getJSONArray("members");
        String createdBy = jsonObject.getString("createdBy");
        for (int i=0; i<members.length();i++) {
            String number= members.get(i).toString();
            if (number.equals(createdBy)) continue; // it stops sending msg to sender again
            SocketChannel recieverSocket = Database.userSocketChannelMap.get(number);
            try {
                dataSender.send(recieverSocket,jsonObject.toString());
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("I came here!");
//                try {
//                    recieverSocket.close();
//                } catch (IOException ex) {
//                    throw new RuntimeException(ex);
//                }
                List<JSONObject> pendingMessages = Database.pendingMessages.get(number);
                if (pendingMessages == null || pendingMessages.isEmpty()) {
                    List<JSONObject> jsonObjects = new ArrayList<>();
                    Database.pendingMessages.put(number,jsonObjects);
                }
                Database.pendingMessages.get(number).add(jsonObject);
            }
        }


    }
    public static GroupMessageHandler getInstance() {
        if (instance == null) {
            instance = new GroupMessageHandler();
        }
        return instance;
    }

}
