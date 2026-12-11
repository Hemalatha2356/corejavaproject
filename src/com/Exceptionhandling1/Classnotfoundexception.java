package com.Exceptionhandling1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Classnotfoundexception {

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		System.out.println("main mrthod started");
		
		//Connection =null
		//Statement=null;
		//resultset=null
		
		try {
		//loading the driver class
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver class loaded into primary location");
		//conection between jdbc and mysql
		 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dept","root","Hema@2004");
		//create astatement object
		Statement stmt = con.createStatement();
		
		//create a resultset
		
		String str="select * from dept";
		ResultSet rs = stmt.executeQuery(str);
		
		//it repersenting the data
		
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			
		}
		}catch(SQLException e) {
			System.out.println("invalid connection");
		}
		//closing the all connections in related objects
//		finally {
//		if(con!=null)
//			con.close();
//			stmt.close();
//		    rs.close();
//		}
		
		
	}

}
