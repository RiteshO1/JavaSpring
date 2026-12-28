package com.itp.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLDBConnection {

		

		public static Connection getDBConnection() throws Exception

		{

			Class.forName("com.mysql.cj.jdbc.Driver");    //8.0.33 "com.mysql.cj.jdbc.Driver"

			Connection connection = DriverManager.getConnection(

			    "jdbc:mysql://127.0.0.1:3306/batch1", "root", "Ritesh@123"

			);

			return connection;

		}

	}


