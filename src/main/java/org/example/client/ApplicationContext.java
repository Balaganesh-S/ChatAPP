package org.example.client;

import java.net.Socket;
import java.nio.channels.SocketChannel;

public class ApplicationContext {
    private  SocketChannel socket;
    private  DataSender dataSender;
    private  DataReciever dataReciever;
    private static ApplicationContext instance;
    private String number;
    private ApplicationContext() {}
    public static ApplicationContext getInstance() {
        if (instance==null) {
            instance = new ApplicationContext();
        }
        return instance;
    }
    public SocketChannel getSocket() {
        return socket;
    }

    public void setSocket(SocketChannel socket) {
        this.socket = socket;
    }

    public DataSender getDataSender() {
        return dataSender;
    }

    public void setDataSender(DataSender dataSender) {
        this.dataSender = dataSender;
    }

    public DataReciever getDataReciever() {
        return dataReciever;
    }

    public void setDataReciever(DataReciever dataReciever) {
        this.dataReciever = dataReciever;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
