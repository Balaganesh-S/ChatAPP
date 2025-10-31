package org.example.server;

import org.json.JSONObject;

import java.nio.channels.SocketChannel;

public class UserRequestHandler {
    private UserRequestHandler() {}
    public static UserRequestHandler instance;
//    public  void requestProcessor(JSONObject jsonObject, SocketChannel socket) {
//        String type = jsonObject.getString("type");
//        switch (type) {
//            case "REGISTER":
//                System.out.println(jsonObject.toString());
//                User user = new User(jsonObject.getString("number"),jsonObject.getString("name"));
//                Registration registration = new NumberBasedRegistration();
//                RegistrationStrategy registrationStrategy = new RegistrationStrategy(registration);
//                if (registrationStrategy.doRegistration(user,socket)) {
//                    System.out.println("Registered Successfully!");
//                }
//                else {
//                    System.out.println("User Already Exists!");
//
//                }
//                break;
//            case "SEND":
//                System.out.println(jsonObject.toString());
//                String number = jsonObject.getString("number");
//
//                String message = jsonObject.getString("message");
//
//                new MessageHandler().sendMessage(number,message);
//        }
//    }
    public static UserRequestHandler getInstance() {
        if (instance == null) {
            instance = new UserRequestHandler();
        }
        return instance;
    }
}
