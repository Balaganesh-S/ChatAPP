package org.example.client;

import org.json.JSONObject;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

public class DataSender implements Runnable{
    private final SocketChannel socket;
    private final BlockingQueue<String> messageQueue = new LinkedBlockingQueue<String>();
    private final ByteBuffer buffer = ByteBuffer.allocate(1024);
    private volatile boolean running = true;
    public DataSender(SocketChannel socket) {
        this.socket = socket;
    }
    public void send(String msg) {
        messageQueue.offer(msg);
    }
    public void stop() {
        running = false;

    }
    @Override
    public void run() {
        try {
            while (running) {
                String data = messageQueue.take();
                buffer.put(data.getBytes("UTF-8"));
                buffer.flip();
                socket.write(buffer);
                buffer.clear();
                System.out.println("data written on socket!");
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}
