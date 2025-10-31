package org.example.server.command;

import org.example.server.*;
import org.json.JSONObject;

import java.nio.channels.SocketChannel;

public class RegisterUserCommand implements Command {
    private String name;

    public RegisterUserCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute(JSONObject jsonObject) {
        System.out.println("I am in register command");
        User user = new User(jsonObject.getString("number"),jsonObject.getString("name"));
        Registration registration = new NumberBasedRegistration();
        RegistrationStrategy registrationStrategy = new RegistrationStrategy(registration);
        SocketChannel socket = ApplicationContextHolder.get().getSocket();
        if (registrationStrategy.doRegistration(user,socket)) {
            System.out.println("Registered Successfully!");
        }
        else {
            System.out.println("User Already Exists!");

        }
    }

    @Override
    public String getName() {
        return name;
    }
}
