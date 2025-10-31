package org.example.server;

import java.nio.channels.SocketChannel;

public class RegistrationStrategy {
    private Registration registration;
    public RegistrationStrategy(Registration registration) {
        this.registration = registration;
    }

    public Registration getRegistration() {
        return registration;
    }

    public void setRegistration(Registration registration) {
        this.registration = registration;
    }

    public boolean doRegistration(User user, SocketChannel socket) {
        return registration.register(user,socket);
    }
}
