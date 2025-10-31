package org.example.client;

import org.json.JSONObject;

import java.net.Socket;
import java.util.Scanner;

public class UserRegistrationService {
    private DataSender dataSender = ApplicationContext.getInstance().getDataSender();
    private Scanner scanner = new Scanner(System.in);
    public void register() {

        JSONObject jsonObject = new JSONObject();
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Enter your mobile Number: ");
        String number = scanner.nextLine();
        jsonObject = new JSONObject();
        jsonObject.put("type","REGISTER");
        jsonObject.put("name", name);
        jsonObject.put("number",number);
        System.out.println("Data's Read");
        ApplicationContext.getInstance().setNumber(number);
        dataSender.send(jsonObject.toString());
    }
}
