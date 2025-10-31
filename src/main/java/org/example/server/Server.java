package org.example.server;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.concurrent.*;

public class Server {
    public static void main(String[] args) {

        try {
            ExecutorService executorService = Executors.newFixedThreadPool(10);
            SocketAddress address = new InetSocketAddress(8080);
            ServerSocketChannel server = ServerSocketChannel.open();
            server.bind(address);
            while (true) {
                SocketChannel socket = server.accept();
                executorService.execute(new UserHandler(socket));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
