package com.db;

public interface Connection {

    boolean dbConnect(String dbServerHostName,String userName,String pwd );
}


//SQLServer ,Oracle , Mysql, Postgre, AWS clouddb, Azure clouddb, google clouddb