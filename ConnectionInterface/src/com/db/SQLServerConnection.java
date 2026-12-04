package com.db;

public class SQLServerConnection implements Connection{
    @Override
    public boolean dbConnect(String dbServerHostName, String userName, String pwd) {
       // complex logic to connect to SQLserver

        System.out.println("Connected SQL server");

        return true;
    }
}
