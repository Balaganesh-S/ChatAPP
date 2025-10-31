package org.example.console;


import org.example.client.ApplicationContext;

import java.io.IOException;

public class ExitCommand implements Command{
    private String name;

    public ExitCommand(String name) {
        this.name = name;
    }


    @Override
    public void execute() {
        try {
            System.out.println("Closing the socket....");
            ApplicationContext.getInstance().getSocket().close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getName() {
        return name;
    }
}
