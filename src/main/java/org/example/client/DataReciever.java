package org.example.client;

import org.example.client.commands.RequestInvoker;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

public class DataReciever implements Runnable { // this needs to change to recieve multiple times
    private SocketChannel socket;
    public DataReciever(SocketChannel socket) {
        this.socket = socket;
    }
    private ByteBuffer buffer = ByteBuffer.allocate(1024);
    private BlockingQueue<String> blockingQueue = new LinkedBlockingQueue<>();


    @Override
    public void run() {
        try {
            while((socket.read(buffer))!=-1) {
                buffer.flip();
                byte[] data = new byte[buffer.remaining()];
                buffer.get(data);
                String message = new String(data,"UTF-8");
                System.out.println("Data recieved from server!");
                System.out.println(message);
                buffer.clear();
                RequestInvoker.getInstance().invoker(message);
//                blockingQueue.offer(message);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
