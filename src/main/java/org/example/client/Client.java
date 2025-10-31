package org.example.client;

import org.example.client.commands.AddToGroupCommand;
import org.example.client.commands.RecieveGroupMessageCommand;
import org.example.client.commands.RecieveMessageCommand;
import org.example.client.commands.RequestInvoker;
import org.example.console.Command;
import org.example.console.ConsoleForInput;
import org.example.console.RegisterCommand;
import org.example.console.SendHeartBeatSignalCommand;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
//    public static Scanner scanner = new Scanner(System.in);
//    public static String sendRequest() {
//        System.out.println("1.Register\n2. Send Message");
//        int ch = scanner.nextInt();scanner.nextLine();
//        String number;
//        String message;
//        JSONObject jsonObject;
//        switch (ch) {
//            case 1:
//                System.out.println("Enter your name: ");
//                String name = scanner.nextLine();
//                System.out.println("Enter your mobile Number: ");
//                number = scanner.nextLine();
//                jsonObject = new JSONObject();
//                jsonObject.put("type","REGISTER");
//                jsonObject.put("name", name);
//                jsonObject.put("number",number);
//                System.out.println("Data's Read");
//                return jsonObject.toString();
//            case 2:
//                System.out.println("Enter mobile Number: ");
//                number = scanner.nextLine();
//                System.out.println("Enter the message ");
//                message = scanner.nextLine();
//                jsonObject = new JSONObject();
//                jsonObject.put("type","SEND");
//                jsonObject.put("number",number);
//                jsonObject.put("message",message);
//                System.out.println(jsonObject.toString());
//                return jsonObject.toString();
//
//        }
//        return "";
//    }
    public static void main(String[] args) {
        try {
            ExecutorService executorService = Executors.newFixedThreadPool(2);
            SocketChannel socket = SocketChannel.open();
            SocketAddress address = new InetSocketAddress("localhost",8080);
            socket.connect(address);
            DataSender dataSender = new DataSender(socket);
            DataReciever dataReciever = new DataReciever(socket);
            executorService.submit(dataSender);
            executorService.submit(dataReciever);
            ApplicationContext applicationContext = ApplicationContext.getInstance();
            applicationContext.setSocket(socket);
            applicationContext.setDataSender(dataSender);
            applicationContext.setDataReciever(dataReciever);
            ConsoleForInput console = new ConsoleForInput();
            Command register = new RegisterCommand("register");
            register.execute();

            org.example.client.commands.Command addToGroup = new AddToGroupCommand("ADD-TO-GROUP");
            org.example.client.commands.Command recieveChat = new RecieveMessageCommand("RECEIVE-MESSAGE");
            org.example.client.commands.Command recieveGroupMessage = new RecieveGroupMessageCommand("RECEIVE-GROUP-MESSAGE");
            RequestInvoker invoker = RequestInvoker.getInstance();
            invoker.addCommands(addToGroup);
            invoker.addCommands(recieveChat);
            invoker.addCommands(recieveGroupMessage);



            while (true) {
                new SendHeartBeatSignalCommand("SIGNAL").execute();
                console.show();
            }
//            socket.close();
//            executorService.shutdown();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
