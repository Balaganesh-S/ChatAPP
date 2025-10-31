package org.example.server;

import java.nio.channels.SocketChannel;

public class ApplicationContext {
    private DataSender dataSender;
    private DataReciever dataReciever;
    private SocketChannel socket;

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

    public SocketChannel getSocket() {
        return socket;
    }

    public void setSocket(SocketChannel socket) {
        this.socket = socket;
    }
}
