package com.banking;
import java.sql.*;

public class DBConnection 
{
	public static Connection get()
	{
		Connection con = null;
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/banking","root","root");
			 
			return con;
		}
		catch(Exception e)
		{
			return null;
		}
	}
}
