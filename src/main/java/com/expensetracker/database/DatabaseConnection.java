package com.expensetracker.database;

import java.sql.*;

public class DatabaseConnection {

    private static final String URL = "jdbc:h2:./data/expensetracker";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static Connection connection;

    public static Connection getConnection() {

        try{
            if(connection == null) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection(){

        try {
            if(connection != null) {
                connection.close();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }


    public static void createTables()  {

        try {
            Statement stm = getConnection().createStatement();
            stm.execute("CREATE TABLE IF NOT EXISTS users (\n" +
                    " userId INT AUTO_INCREMENT PRIMARY KEY,\n" +
                    " name VARCHAR(50),\n" +
                    " email VARCHAR(50),\n" +
                    " password VARCHAR(50)\n"+
                    ")");
            stm.execute("CREATE TABLE IF NOT EXISTS categories (\n" +
                    " categoryId INT AUTO_INCREMENT PRIMARY KEY,\n" +
                    " name VARCHAR(50),\n" +
                    " userId INT,\n" +
                    " FOREIGN KEY (userId) REFERENCES users(userId)\n" +
                    ")");
            stm.execute("CREATE TABLE IF NOT EXISTS expenses (\n" +
                    " expenseId INT AUTO_INCREMENT PRIMARY KEY,\n" +
                    " title VARCHAR(50),\n" +
                    " amount DECIMAL(10,2),\n" +
                    " description VARCHAR(255),\n" +
                    " date DATE,\n" +
                    " categoryId INT,\n" +
                    " userId INT,\n" +
                    " FOREIGN KEY (categoryId) REFERENCES categories(categoryId),\n" +
                    " FOREIGN KEY (userId) REFERENCES users(userId)\n"+
                    ")");
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
