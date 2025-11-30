package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Usa questa classe per connetterti al database.
 */
public class DatabaseConnection {
	   
	/**
	 * Proprietà di configurazione per la connessione al database. 
	 */
    private static final String DB_NAME = "javatest";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    
    /**
     * Proprietà più sensibili di configurazione al database.
     * 
     * NOTA: Modifica queste voci solo se sai cosa stai facendo!
     */
    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "3306";
    private static final String DB_TYPE = "mysql";

    public static Connection init() {
    	final String DB_URL = "jdbc:" + DB_TYPE + "://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;
    	
    	System.out.println(DB_URL);
    	
    	try {
    		Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    		
    		System.out.println("[SUCCESS] Connessione al database avvenuta con successo!");
    		
    		return conn;
    	} catch (SQLException e) {
    		throw new Error(e.toString());
    	}
    	
    }

}
