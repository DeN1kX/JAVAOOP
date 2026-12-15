package ru.demin.exceptions;

import ru.demin.exceptions.ConnectionLostException;
import ru.demin.exceptions.AlreadyClosedException;

import java.util.Random;

public class Connection {

    private final String address;
    private boolean open = true;

    private final Random random = new Random();

    public Connection(String address) {
        this.address = address;
    }

    public String nextString() throws ConnectionLostException {

        if (!open) {
            throw new AlreadyClosedException();
        }

        if (random.nextBoolean()) {
            return "test connection";
        }

        throw new ConnectionLostException(
                "Потеряно подключение к " + address
        );
    }

    public void close() {
        open = false;
    }

    public boolean isOpen() {
        return open;
    }
}