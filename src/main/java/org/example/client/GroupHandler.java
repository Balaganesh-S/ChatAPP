package org.example.client;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class GroupHandler {
    private static GroupHandler instance;
    private List<Group> groups = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private DataSender dataSender = ApplicationContext.getInstance().getDataSender();

    private GroupHandler() {}

    public static GroupHandler getInstance() {
        if (instance == null) {
            instance = new GroupHandler();
        }
        return instance;
    }

    public void createGroup(String name, List<String> numbers,boolean isNewGroup) {
        System.out.println("I am inside create group method!");
        Group group = new Group(name);
        group.setMembers(numbers);
        groups.add(group);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type","CREATE-GROUP");
        jsonObject.put("name",name);
        jsonObject.put("members",group.getMembers());
        jsonObject.put("createdBy",ApplicationContext.getInstance().getNumber());
        if (isNewGroup) {
            dataSender.send(jsonObject.toString());
        }
    }
    public void listAllGroups() {
        for (int i=0;i< groups.size();i++) {
            Group group = groups.get(i);
            System.out.println(i+" "+ group.getName());
        }
    }

    public void sendMessage() {
        listAllGroups();
        System.out.println("choose the group to send the message");
        int ch = scanner.nextInt();scanner.nextLine();
        System.out.println("enter the message to send");
        String messageText = scanner.nextLine();
        Message message = new Message();
        message.setMessage(messageText);
        message.setFrom(ApplicationContext.getInstance().getNumber());
        message.setDate(new Date());
        JSONObject jsonObject = new JSONObject();
        Group group = groups.get(ch);
        jsonObject.put("type","GROUP");
        jsonObject.put("from",ApplicationContext.getInstance().getNumber());
        jsonObject.put("name",group.getName());
        List<String> numbers = group.getMembers();
//        for (Member member : group.getMembers()) {
//            numbers.add(member.getNumber());
//        }
        JSONObject msgJsonObject = new JSONObject();
        msgJsonObject.put("message",message.getMessage());
        msgJsonObject.put("from",message.getFrom());
        msgJsonObject.put("date",message.getDate());

        jsonObject.put("message",msgJsonObject);
        jsonObject.put("members",numbers);
        dataSender.send(jsonObject.toString());

        group.getMesssages().add(message);

    }

    public void viewGroup() {
        listAllGroups();
        System.out.println("choose the group to view");
        int ch = scanner.nextInt();scanner.nextLine();
        for (Message message : groups.get(ch).getMesssages()) {
            System.out.println("from :"+message.getFrom());
            System.out.println("message: "+message.getMessage());
            if (message.getDate()==null) {
                System.out.println("date : not recived from server\n");
            }
            else {
                System.out.println("date " + message.getDate().toString() + "\n");
            }
        }
    }

    public void receiveMessage(String groupName, Message message) {
        for (Group group : groups) {
            if (group.getName().equals(groupName)) {
                group.getMesssages().add(message);
            }
        }
    }

    public List<Group> getGroups() {
        return groups;
    }

}
