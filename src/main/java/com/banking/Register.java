package com.banking;

import java.sql.*;
import java.io.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		 PrintWriter out = response.getWriter();
		 response.setContentType("text/html");
		 
		 String username = request.getParameter("uname").trim();
		 String password = request.getParameter("pwd").trim();
		 
		 try
		 {
			Connection con = DBConnection.get();
			
			String sql = "INSERT INTO register VALUES(?,?)";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, username);
			ps.setString(2, password);
			
			int count = ps.executeUpdate();
			
			if(count>0)
			{
				out.println("<h3 style='text-align:center'>Sucessfully registered - Now Login</h3>");
				RequestDispatcher rd = request.getRequestDispatcher("/login.html");
				rd.include(request, response);
			}
			else
			{
				out.println("<h3 style='text-align:center'>Registration Failed - Try Again</h3>");
				RequestDispatcher rd = request.getRequestDispatcher("/register.html");
				rd.include(request, response);
			}
			
		 }
		 catch(SQLException e)
		 {
			 out.println("<h3 style='text-align:center'>Database Error: "+e.getMessage()+"</h3>");
		 }
		
	}

}
