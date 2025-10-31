package org.example.server;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.concurrent.Callable;

public class DataReciever  {
    private SocketChannel socket;
    public DataReciever(SocketChannel socket) {
        this.socket = socket;
    }

    public String receive() {
        ByteBuffer buffer = ByteBuffer.allocate(1024);
        String request = "";
        try {
            int bytesRead;
            while ((bytesRead = socket.read(buffer)) > 0) { // read available data
                buffer.flip();
                byte[] data = new byte[buffer.remaining()];
                buffer.get(data);
                request = new String(data,"UTF-8");
                System.out.println("Data Recieved in server!");
                System.out.println(request);
                buffer.clear();
                return request;
            }


        } catch (IOException e) {
            throw new RuntimeException("Error reading from socket", e);
        }
        return request;
    }
}
