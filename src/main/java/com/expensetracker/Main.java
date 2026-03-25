package com.expensetracker;

import com.expensetracker.database.DatabaseConnection;
import com.expensetracker.database.H2ConsoleServer;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        H2ConsoleServer.startConsole();

        System.out.println("Application gestartet");

        /*Connection connection = DatabaseConnection.getConnection();

        if (connection != null) {
            System.out.println("Connection gestartet");
        }else {
            System.out.println("Connection nicht gestartet");
        }
         */

        DatabaseConnection.createTables();
    }
}

