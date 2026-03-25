package com.expensetracker.database;

import org.h2.tools.Server;


public class H2ConsoleServer {

    public static void startConsole() {
        try {
            Server.createWebServer("-web", "-webAllowOthers", "-webPort", "8082").start();
            System.out.println("H2 Console gestartet: http://localhost:8082");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
