package org.example.console;

import org.example.client.GroupHandler;
import org.example.client.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CreateGroupCommand implements Command{
    private String name;
    private Scanner scanner = new Scanner(System.in);

    public CreateGroupCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        System.out.println("i am in create group");
        GroupHandler groupHandler = GroupHandler.getInstance();
        System.out.println("Enter the group name:");
        String name = scanner.nextLine();
        System.out.println("Enter the number of Participants");
        int n = scanner.nextInt();scanner.nextLine();
        List<String> numbers = new ArrayList<>();
        for (int i=0;i<n;i++) {
            System.out.println("Enter the number of participant "+(i+1));
            String number = scanner.nextLine();
            numbers.add(number);
        }
        groupHandler.createGroup(name,numbers,true);
    }

    @Override
    public String getName() {
        return name;
    }
}
