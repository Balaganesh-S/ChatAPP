package org.example.server;

import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.Map;

public class NumberBasedRegistration implements Registration{

    @Override
    public boolean register(User user, SocketChannel socket) {
        Map<String, SocketChannel> userSocketMap = Database.userSocketChannelMap;
        HashMap<String, String> account = Database.account;
//        if (userSocketMap.containsKey(user.getNumber())) {
//            return false;
//        }
        userSocketMap.put(user.getNumber(),socket);
        account.put(user.getNumber(), user.getName());
        System.out.println(account.get(user.getNumber())+" User registered with chatApp");
        return true;
    }
}
