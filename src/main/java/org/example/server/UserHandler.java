package org.example.server;

import org.example.server.command.*;

import java.nio.channels.SocketChannel;

public class UserHandler implements Runnable{
    private SocketChannel socket;
    public UserHandler(SocketChannel socket) {
        this.socket = socket;
    }
    @Override
    public void run() {


            System.out.println("Client Connected");
            DataReciever dataReciever = new DataReciever(socket);
            DataSender dataSender = new DataSender();
            ApplicationContext applicationContext = new ApplicationContext();
            applicationContext.setDataSender(dataSender);
            applicationContext.setDataReciever(dataReciever);
            applicationContext.setSocket(socket);
            ApplicationContextHolder.set(applicationContext);
            Command send = new MessageSendToClientCommand("SEND");
            Command register = new RegisterUserCommand("REGISTER");
            Command signal = new HeartBeatSignalCommand("SIGNAL");
            Command group = new MessageSendToGroupCommand("GROUP");
            Command createGroup = new CreateGroupCommand("CREATE-GROUP");
            CommandInvoker invoker = new CommandInvoker();
            invoker.addCommand(send);
            invoker.addCommand(register);
            invoker.addCommand(signal);
            invoker.addCommand(group);
            invoker.addCommand(createGroup);

            while (true) {
                String request = dataReciever.receive();
                invoker.invoke(request);
//                UserRequestHandler.getInstance().requestProcessor(jsonObject, socket);
            }

    }
}
