package com.db;

public class MySqL implements Connection{
    @Override
    public boolean dbConnect(String dbServerHostName, String userName, String pwd) {
        // complex logic to connect to SQLserver

        System.out.println("Connected MYSQL server");

        return true;
    }
}
