package ru.demin.task_4_2;

import ru.demin.exceptions.Connection;
import ru.demin.exceptions.ConnectionLostException;

import java.util.Random;

public class ExampleConnector {
    public void register(){
        if(new Random().nextBoolean()){
            throw new RuntimeException();
        }
        System.out.println("register connect");
    }
    public void unregister(){
        System.out.println("unregister connect");
    }
    public void makeConnect(Connection conn) throws ConnectionLostException {
        register();
        conn.nextString();
        unregister();
    }
}
