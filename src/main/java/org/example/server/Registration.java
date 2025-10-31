package org.example.server;

import java.nio.channels.SocketChannel;

public interface Registration {
    public boolean register(User user, SocketChannel socket);
}
