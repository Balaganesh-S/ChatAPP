package org.example.console;

import org.example.client.UserRegistrationService;

public class RegisterCommand implements Command {
    private String name;

    public RegisterCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        System.out.println("i am in register");
        new UserRegistrationService().register();
    }

    @Override
    public String getName() {
        return name;
    }
}
