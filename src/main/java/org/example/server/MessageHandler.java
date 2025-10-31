package org.example.server;

import org.json.JSONObject;

import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MessageHandler {
    public void sendMessage(String number,String message,String from) {
        SocketChannel socket = Database.userSocketChannelMap.get(number);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type","RECEIVE-MESSAGE");
        jsonObject.put("from",from); // this is points to reciever number
        jsonObject.put("message",message);
        try {
            new DataSender().send(socket, jsonObject.toString());
        }
        catch (Exception e){
            e.printStackTrace();
            try {
                socket.close();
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

    public void checkAndSendPendingMessages(String number)  {
        SocketChannel socket = Database.userSocketChannelMap.get(number);
        List<JSONObject> pendingMessages = Database.pendingMessages.get(number);
        if (pendingMessages == null || pendingMessages.isEmpty()) {
            return;
        }
        for (JSONObject jsonObject : pendingMessages) {
            DataSender dataSender = ApplicationContextHolder.get().getDataSender();
            try {
                dataSender.send(socket,jsonObject.toString());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
