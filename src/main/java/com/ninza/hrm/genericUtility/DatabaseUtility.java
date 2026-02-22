package com.ninza.hrm.genericUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.jdbc.Driver;

public class DatabaseUtility {

	static FileUtility fLib= new FileUtility();
	static Connection con = null;

	public void connectToDB() throws SQLException, IOException {
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		con = DriverManager.getConnection(fLib.getDataFromProperties("DBUrl"), 
											fLib.getDataFromProperties("DB_Username"), 
											fLib.getDataFromProperties("DB_Password")); 
	}

	public boolean executeQuery(String query, int columnIndex, String expData) throws SQLException {
		ResultSet result = con.createStatement().executeQuery(query);
		while(result.next()) {
			if(result.getString(columnIndex).equals(expData)) {
				System.out.println(expData+ " data is verified in DB");
				return true;
			}
		}
		System.out.println(expData+ " data is not verified in DB");
		return false;
	}

	public void closeDbConnection() throws SQLException {
		con.close();
	}
}	
