package org.example.console;

public class ConsoleForInput {
    public ConsoleForInput() {

    }
    public void show() {
        Command createGroup = new CreateGroupCommand("create-group");
        Command sendMsgToContact = new SendMessageToContactCommand("to-contact");
        Command sendMsgToGroup = new SendMessageToGroupCommand("to-group");
        Command viewMsgInGroup = new ViewMessageInGroupCommand("in-group");
        Command viewMsgInContact = new ViewMessageInContactCommand("in-contact");
        Command exit =new ExitCommand("exit");
        MenuCommand sendMessage = new MenuCommand("send-message");
        sendMessage.addSubCommand(sendMsgToContact);
        sendMessage.addSubCommand(sendMsgToGroup);
        MenuCommand viewMessage = new MenuCommand("view-message");
        viewMessage.addSubCommand(viewMsgInContact);
        viewMessage.addSubCommand(viewMsgInGroup);
        MenuCommand menu = new MenuCommand("menu");
        menu.addSubCommand(sendMessage);
        menu.addSubCommand(viewMessage);
        menu.addSubCommand(createGroup);
        menu.addSubCommand(exit);
        menu.execute();
    }
}
