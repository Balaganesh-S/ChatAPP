package org.example.console;

import org.example.client.ChatsHandler;

public class SendMessageToContactCommand implements Command{
    private String name;

    public SendMessageToContactCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        System.out.println("i am in send msg to contact");
        ChatsHandler chatsHandler = ChatsHandler.getInstance();
        chatsHandler.sendMessage();
    }

    @Override
    public String getName() {
        return name;
    }
}
