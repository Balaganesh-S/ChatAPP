package org.example.client;

import org.example.mobile.Contact;
import org.example.server.StringToJsonConverter;
import org.json.JSONObject;

import java.nio.channels.SocketChannel;
import java.util.List;
import java.util.Scanner;

public class ChatsHandler {
    public static ChatsHandler instance;
    private DataSender dataSender = ApplicationContext.getInstance().getDataSender();
    private Scanner scanner = new Scanner(System.in);
    private Chats chats;
    private ChatsHandler() {
        chats = new Chats();
    }

//    public List<Contact> getWhatsAPPContact(SocketChannel socket) {
//
//    }
    public void sendMessage() {
        JSONObject jsonObject = new JSONObject();
        System.out.println("Enter mobile Number: ");
        String number = scanner.nextLine();
        System.out.println("Enter the message ");
        String message = scanner.nextLine();
        jsonObject = new JSONObject();
        jsonObject.put("type","SEND");
        jsonObject.put("number",number);
        jsonObject.put("from",ApplicationContext.getInstance().getNumber());
        jsonObject.put("message",message);
        dataSender.send(jsonObject.toString());
        for (Chat chat : chats.getChats()) {
            if (chat.getNumber().equals(number)) {
                chat.getMessages().add(message);
                return;
            }
        }
        Chat chat = new Chat(number,""); //name should be fetched form contacts // or server
        chat.getMessages().add(message);
        chats.getChats().add(chat);

    }
    public void recieveMessage(String message) {

    }

    public void viewAllChats() {
        for (int i=0;i<chats.getChats().size();i++) {
            Chat chat = chats.getChats().get(i);
            System.out.println(i+ " Number: "+chat.getNumber());
        }
    }

    public void viewChat() {
        viewAllChats();
        System.out.println("choose to view the chat");
        int ch = scanner.nextInt();scanner.nextLine();
        Chat chat = chats.getChats().get(ch);
        for (String message : chat.getMessages()) {
            System.out.println(message);
        }
    }

    public static ChatsHandler getInstance() {
        if (instance == null) {
            instance = new ChatsHandler();
        }
        return instance;
    }

    public void recieveChat(JSONObject jsonObject) {
        String from = jsonObject.getString("from");
        String message = jsonObject.getString("message");
        for (Chat chat : chats.getChats()) {
            if (chat.getNumber().equals(from)) {
                chat.getMessages().add(message);
                return;
            }
        }
        Chat chat = new Chat(from,"");
        chat.getMessages().add(message);
        chats.getChats().add(chat);

    }



    

}
