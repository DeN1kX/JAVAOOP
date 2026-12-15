package ru.demin.task_4_2;

import ru.demin.exceptions.Connection;
import ru.demin.exceptions.ConnectionLostException;

public class ConnectionReader {

    public static void readData() throws ConnectionLostException {
        // по условию было ermakov.edu; если нужно — замени на свою фамилию
        Connection connection = new Connection("demin.edu");

        try {
            for (int i = 0; i < 10; i++) {
                System.out.println(connection.nextString());
            }
        } finally {
            connection.close();
        }
    }
}