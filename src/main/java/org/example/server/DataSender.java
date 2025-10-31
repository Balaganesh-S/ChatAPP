package org.example.server;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public class DataSender {
    private ByteBuffer buffer = ByteBuffer.allocate(1024);

    public void send(SocketChannel socket,String data) throws IOException {
            buffer.put(data.getBytes("UTF-8"));
            buffer.flip();
            socket.write(buffer);
            System.out.println("Data send from server!");
            System.out.println(data);
            buffer.clear();
    }
}
