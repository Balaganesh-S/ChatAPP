package org.example.console;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class MenuCommand implements Command{
    private String name;
    private Map<String,Command> subCommands = new LinkedHashMap<>();
    private Scanner inp = new Scanner(System.in);

    public void addSubCommand(Command command) {
        subCommands.put(command.getName(), command);
    }
    public MenuCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        String nextCommand = inp.next();
        Command command = subCommands.get(nextCommand);
        if (command==null) {
            System.out.println(nextCommand + " is command not found");
        }
        else {
            command.execute();
        }

    }

    @Override
    public String getName() {
        return name;
    }
}
